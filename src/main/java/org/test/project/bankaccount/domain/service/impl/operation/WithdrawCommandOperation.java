package org.test.project.bankaccount.domain.service.impl.operation;

import org.test.project.bankaccount.controller.dto.WithdrawRequest;
import org.test.project.bankaccount.controller.dto.WithdrawResponse;
import org.test.project.bankaccount.domain.framework.incoming.CommandOperation;
import org.test.project.bankaccount.domain.framework.outgoing.CommandRepositoryAdapter;
import org.test.project.bankaccount.domain.model.aggregate.AccountAggregate;
import org.test.project.bankaccount.domain.repository.io.AccountCommand;
import org.test.project.bankaccount.domain.repository.io.AccountQuery;

public class WithdrawCommandOperation
    extends CommandOperation<
        CommandRepositoryAdapter<AccountAggregate, AccountQuery, Long, AccountCommand>,
        AccountAggregate,
        AccountQuery,
        AccountCommand,
        Long,
        WithdrawRequest,
        WithdrawResponse> {

  public WithdrawCommandOperation(
      CommandRepositoryAdapter repositoryAdapter, WithdrawRequest request) {
    super(repositoryAdapter, request);
  }

  @Override
  protected AccountQuery buildReadCommand() {
    return AccountQuery.builder().byCardId(request.getCardId()).build();
  }

  @Override
  protected AccountAggregate executeOperation(AccountAggregate aggregate) {
    return aggregate.withdraw(request.getAmount());
  }

  @Override
  protected AccountCommand buildWriteCommand(AccountAggregate aggregate) {
    return new AccountCommand(aggregate);
  }

  @Override
  protected WithdrawResponse mapToResponse(Long writeResult) {
    return WithdrawResponse.builder().transactionId(writeResult).build();
  }
}
