package org.test.project.bankaccount.domain.model.aggregate;

import static org.test.project.bankaccount.domain.model.util.AccountHelper.recalculateBalance;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Set;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.test.project.bankaccount.domain.framework.error.ValidationException;
import org.test.project.bankaccount.domain.framework.object.AggregateRoot;
import org.test.project.bankaccount.domain.model.simple.TransactionType;
import org.test.project.bankaccount.infrastructure.entity.AccountEntity;
import org.test.project.bankaccount.infrastructure.entity.TransactionEntity;

@Getter
@RequiredArgsConstructor
public class AccountTransferAggregate extends AggregateRoot<AccountTransferAggregate> {

  private final AccountEntity fromAccount;
  private final AccountEntity toAccount;

  @Override
  public AccountTransferAggregate validate() throws ValidationException {
    Set.of(fromAccount, toAccount)
        .forEach(
            account -> {
              if (account.getBalance().signum() < 0) {
                throw new ValidationException(
                    "Insufficient balance in account %s for transfer".formatted(account.getIban()));
              }
            });
    return this;
  }

  /**
   * Transfer operation: creates transfer transactions in both "from" account and "to" account and
   * updates the account balances.
   */
  public AccountTransferAggregate transfer(BigDecimal transferAmount) {

    TransactionEntity fromTransaction =
        TransactionEntity.builder()
            .account(fromAccount)
            .type(TransactionType.TRANSFER)
            .description("Transfer to account " + toAccount.getIban())
            .amount(transferAmount.negate())
            .transactionDate(LocalDateTime.now())
            .build();
    fromAccount.getTransactions().add(fromTransaction);
    recalculateBalance(fromAccount);

    TransactionEntity toTransaction =
        TransactionEntity.builder()
            .account(toAccount)
            .type(TransactionType.TRANSFER)
            .description("Transfer from account " + fromAccount.getIban())
            .amount(transferAmount)
            .transactionDate(LocalDateTime.now())
            .build();
    toAccount.getTransactions().add(toTransaction);
    recalculateBalance(toAccount);

    return this;
  }
}
