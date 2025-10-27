Feature: Account management

  Scenario: View the balance of an existing account

    Given the account JohnAccount exists:
      | type     | SAVINGS            |
      | iban     | NL63RABO7356737620 |
      | owner    | John Doe           |
      | email    | johndoe@email.com  |
      | status   | ACTIVE             |
      | currency | EUR                |
      | balance  | 800.00             |
    And the card JohnDebitCard exists:
      | account        | JohnAccount      |
      | type           | DEBIT            |
      | number         | 4242424242424242 |
      | expirationDate | 2026-12-31       |
      | active         | true             |
    And the transaction JohnInitBalance exists:
      | account     | JohnAccount     |
      | type        | DEPOSIT         |
      | amount      | 1000.00         |
      | description | Initial balance |
    And the transaction JohnATMWithdrawal exists:
      | account     | JohnAccount    |
      | card        | JohnDebitCard  |
      | type        | WITHDRAWAL     |
      | amount      | -200.00        |
      | description | ATM Withdrawal |
    And the transaction JohnPurchase exists:
      | account     | JohnAccount    |
      | card        | JohnDebitCard  |
      | type        | PAYMENT        |
      | amount      | -100.00        |
      | description | ATM Withdrawal |
    When user john_doe requests the balance of the account JohnAccount
    Then expect the response has an account balance of EUR "800.00"

