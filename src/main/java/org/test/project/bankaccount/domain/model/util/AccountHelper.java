package org.test.project.bankaccount.domain.model.util;

import java.math.BigDecimal;
import org.test.project.bankaccount.infrastructure.entity.AccountEntity;
import org.test.project.bankaccount.infrastructure.entity.TransactionEntity;

public class AccountHelper {

  private AccountHelper() {}

  public static void recalculateBalance(AccountEntity account) {
    account.setBalance(
        account.getTransactions().stream()
            .map(TransactionEntity::getAmount)
            .reduce(BigDecimal.ZERO, BigDecimal::add));
  }
}
