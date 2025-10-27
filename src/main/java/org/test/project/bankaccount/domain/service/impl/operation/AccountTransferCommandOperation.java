package org.test.project.bankaccount.domain.service.impl.operation;

import java.util.Set;
import org.test.project.bankaccount.controller.dto.TransferRequest;
import org.test.project.bankaccount.controller.dto.TransferResponse;
import org.test.project.bankaccount.domain.framework.incoming.CommandOperation;
import org.test.project.bankaccount.domain.framework.outgoing.CommandRepositoryAdapter;
import org.test.project.bankaccount.domain.model.aggregate.AccountTransferAggregate;
import org.test.project.bankaccount.domain.repository.io.AccountTransferCommand;
import org.test.project.bankaccount.domain.repository.io.AccountTransferQuery;

public class AccountTransferCommandOperation
    extends CommandOperation<
        CommandRepositoryAdapter<
            AccountTransferAggregate, AccountTransferQuery, Set<Long>, AccountTransferCommand>,
        AccountTransferAggregate,
        AccountTransferQuery,
        AccountTransferCommand,
        Set<Long>,
        TransferRequest,
        TransferResponse> {

  public AccountTransferCommandOperation(
      CommandRepositoryAdapter repositoryAdapter, TransferRequest request) {
    super(repositoryAdapter, request);
  }

  @Override
  protected AccountTransferQuery buildReadCommand() {
    return AccountTransferQuery.builder()
        .fromAccountId(request.getFromAccount())
        .toAccountId(request.getToAccount())
        .build();
  }

  @Override
  protected AccountTransferAggregate executeOperation(AccountTransferAggregate aggregate) {
    return aggregate.transfer(request.getAmount());
  }

  @Override
  protected AccountTransferCommand buildWriteCommand(AccountTransferAggregate aggregate) {
    return new AccountTransferCommand(aggregate);
  }

  @Override
  protected TransferResponse mapToResponse(Set<Long> writeResult) {
    return TransferResponse.builder().transactionIds(writeResult).build();
  }
}
