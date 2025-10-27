Feature: Money withdrawal

  Background:
    Given the account JohnAccount exists:
      | type     | SAVINGS            |
      | iban     | NL63RABO7356737620 |
      | owner    | John Doe           |
      | email    | johndoe@email.com  |
      | status   | ACTIVE             |
      | currency | EUR                |
      | balance  | 800.00             |
    And the transaction JohnInitBalance exists:
      | account     | JohnAccount     |
      | type        | DEPOSIT         |
      | amount      | 800.00          |
      | description | Initial balance |
    And the card JohnDebitCard exists:
      | account        | JohnAccount      |
      | type           | DEBIT            |
      | number         | 4242424242424242 |
      | expirationDate | 2026-12-31       |
      | active         | true             |
    And the card JohnCreditCard exists:
      | account        | JohnAccount      |
      | type           | CREDIT           |
      | number         | 5555555555554444 |
      | expirationDate | 2027-01-31       |
      | active         | true             |

  Scenario: Withdraw money from an existing account using a debit card

    When user john_doe withdraws EUR "300.00" from the account using the card JohnDebitCard
    Then expect the response is ok
    And expect a transaction is created in account JohnAccount with:
      | card        | JohnDebitCard  |
      | type        | WITHDRAWAL     |
      | amount      | -300.00        |
      | description | ATM Withdrawal |
    And expect the account JohnAccount is updated with new balance of EUR "500.00"

  Scenario: Withdraw money from an existing account using a credit card

    When user john_doe withdraws EUR "200.00" from the account using the card JohnCreditCard
    Then expect the response is ok
    And expect a transaction is created in account JohnAccount with:
      | card        | JohnCreditCard |
      | type        | WITHDRAWAL     |
      | amount      | -200.00        |
      | description | ATM Withdrawal |
    And expect a transaction is created in account JohnAccount with:
      | card        |                 |
      | type        | INTEREST        |
      | amount      | -2.00           |
      | description | Credit Interest |
    And expect the account JohnAccount is updated with new balance of EUR "598.00"

  Scenario: Withdraw money from an existing account without sufficient funds using a debit card

    When user john_doe withdraws EUR "800.01" from the account using the card JohnDebitCard
    Then expect the response is an error with message "Insufficient balance in account for withdrawal"

  Scenario: Withdraw money from an existing account without sufficient funds using a credit card

    When user john_doe withdraws EUR "798.01" from the account using the card JohnCreditCard
    Then expect the response is an error with message "Insufficient balance in account for withdrawal"
