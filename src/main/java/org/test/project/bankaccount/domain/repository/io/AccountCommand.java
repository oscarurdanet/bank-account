package org.test.project.bankaccount.domain.repository.io;

import org.test.project.bankaccount.domain.framework.outgoing.WriteCommand;
import org.test.project.bankaccount.domain.model.aggregate.AccountAggregate;

public class AccountCommand extends WriteCommand<AccountAggregate> {

  public AccountCommand(AccountAggregate aggregateRoot) {
    super(aggregateRoot);
  }
}
