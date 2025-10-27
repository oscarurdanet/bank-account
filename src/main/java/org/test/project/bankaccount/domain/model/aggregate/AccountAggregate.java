package org.test.project.bankaccount.domain.model.aggregate;

import static org.test.project.bankaccount.domain.model.util.AccountHelper.recalculateBalance;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import lombok.Getter;
import org.test.project.bankaccount.domain.framework.error.ValidationException;
import org.test.project.bankaccount.domain.framework.object.AggregateRoot;
import org.test.project.bankaccount.domain.model.simple.CardType;
import org.test.project.bankaccount.domain.model.simple.TransactionType;
import org.test.project.bankaccount.infrastructure.entity.AccountEntity;
import org.test.project.bankaccount.infrastructure.entity.CardEntity;
import org.test.project.bankaccount.infrastructure.entity.TransactionEntity;

@Getter
public class AccountAggregate extends AggregateRoot<AccountAggregate> {

  private final AccountEntity account;
  private final CardEntity card;
  private final List<TransactionEntity> transactions;

  public AccountAggregate(CardEntity card) {
    this.card = card;
    this.account = card.getAccount();
    this.transactions = account.getTransactions();
  }

  public AccountAggregate(AccountEntity account) {
    this.card = null;
    this.account = account;
    this.transactions = account.getTransactions();
  }

  @Override
  public AccountAggregate validate() throws ValidationException {
    if (account.getBalance().signum() < 0) {
      throw new ValidationException("Insufficient balance in account for withdrawal");
    }
    return this;
  }

  /**
   * Withdraw operation: creates withdrawal transaction and updates the account balance. If a credit
   * card is used, and additional interest transaction is created.
   */
  public AccountAggregate withdraw(BigDecimal amount) {

    BigDecimal effectiveAmount = amount.negate();
    TransactionEntity transaction =
        TransactionEntity.builder()
            .account(account)
            .card(card)
            .type(TransactionType.WITHDRAWAL)
            .description("ATM Withdrawal")
            .amount(effectiveAmount)
            .transactionDate(LocalDateTime.now())
            .build();
    transactions.add(transaction);

    if (CardType.CREDIT.equals(card.getCardType())) {
      BigDecimal interestAmount = effectiveAmount.multiply(new BigDecimal("0.01"));
      TransactionEntity interestTransaction =
          TransactionEntity.builder()
              .account(account)
              .type(TransactionType.INTEREST)
              .description("Credit Interest")
              .amount(interestAmount)
              .transactionDate(LocalDateTime.now())
              .build();
      transactions.add(interestTransaction);
    }
    recalculateBalance(account);

    return this;
  }
}
