Feature: Money transfer

  Background:
    Given the account JohnCurrentAccount exists:
      | type     | SAVINGS            |
      | iban     | NL63RABO7356737620 |
      | owner    | John Doe           |
      | email    | johndoe@email.com  |
      | status   | ACTIVE             |
      | currency | EUR                |
      | balance  | 200.00             |
    Given the account JohnSavingsAccount exists:
      | type     | SAVINGS            |
      | iban     | NL21ABNA7356737620 |
      | owner    | John Doe           |
      | email    | johndoe@email.com  |
      | status   | ACTIVE             |
      | currency | EUR                |
      | balance  | 800.00             |
    And the transaction CurrentInitBalance exists:
      | account     | JohnCurrentAccount |
      | type        | DEPOSIT            |
      | amount      | 200.00             |
      | description | Initial balance    |
    And the transaction SavingsInitBalance exists:
      | account     | JohnSavingsAccount |
      | type        | DEPOSIT            |
      | amount      | 800.00             |
      | description | Initial balance    |

  Scenario: Transfer money from a current account to a savings account

    When user john_doe transfers EUR "150.00" from account JohnCurrentAccount to account JohnSavingsAccount
    Then expect the response is ok
    And expect a transaction is created in account JohnCurrentAccount with:
      | type        | TRANSFER                               |
      | amount      | -150.00                                |
      | description | Transfer to account NL21ABNA7356737620 |
    And expect the account JohnCurrentAccount is updated with new balance of EUR "50.00"
    And expect a transaction is created in account JohnSavingsAccount with:
      | type        | TRANSFER                                 |
      | amount      | 150.00                                   |
      | description | Transfer from account NL63RABO7356737620 |
    And expect the account JohnSavingsAccount is updated with new balance of EUR "950.00"

  Scenario: Transfer money from a savings account to a current account

    When user john_doe transfers EUR "500.00" from account JohnSavingsAccount to account JohnCurrentAccount
    Then expect the response is ok
    And expect a transaction is created in account JohnSavingsAccount with:
      | type        | TRANSFER                               |
      | amount      | -500.00                                |
      | description | Transfer to account NL63RABO7356737620 |
    And expect the account JohnSavingsAccount is updated with new balance of EUR "300.00"
    And expect a transaction is created in account JohnCurrentAccount with:
      | type        | TRANSFER                                 |
      | amount      | 500.00                                   |
      | description | Transfer from account NL21ABNA7356737620 |
    And expect the account JohnCurrentAccount is updated with new balance of EUR "700.00"

  Scenario: Transfer money from a current account with insufficient funds

    When user john_doe transfers EUR "300.00" from account JohnCurrentAccount to account JohnSavingsAccount
    Then expect the response is an error with message "Insufficient balance in account NL63RABO7356737620 for transfer"

  Scenario: Transfer money from a savings account with insufficient funds

    When user john_doe transfers EUR "1000.00" from account JohnSavingsAccount to account JohnCurrentAccount
    Then expect the response is an error with message "Insufficient balance in account NL21ABNA7356737620 for transfer"

