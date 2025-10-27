package org.test.project.bankaccount.domain.repository.io;

import org.test.project.bankaccount.domain.framework.outgoing.WriteCommand;
import org.test.project.bankaccount.domain.model.aggregate.AccountTransferAggregate;

public class AccountTransferCommand extends WriteCommand<AccountTransferAggregate> {

  public AccountTransferCommand(AccountTransferAggregate aggregateRoot) {
    super(aggregateRoot);
  }
}
