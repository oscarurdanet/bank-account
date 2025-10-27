package org.test.project.bankaccount.domain.service.impl;

import java.util.Set;
import java.util.concurrent.CompletableFuture;
import lombok.AllArgsConstructor;
import org.test.project.bankaccount.controller.dto.TransferRequest;
import org.test.project.bankaccount.controller.dto.TransferResponse;
import org.test.project.bankaccount.controller.dto.WithdrawRequest;
import org.test.project.bankaccount.controller.dto.WithdrawResponse;
import org.test.project.bankaccount.domain.framework.outgoing.CommandRepositoryAdapter;
import org.test.project.bankaccount.domain.model.aggregate.AccountAggregate;
import org.test.project.bankaccount.domain.model.aggregate.AccountTransferAggregate;
import org.test.project.bankaccount.domain.repository.io.AccountCommand;
import org.test.project.bankaccount.domain.repository.io.AccountQuery;
import org.test.project.bankaccount.domain.repository.io.AccountTransferCommand;
import org.test.project.bankaccount.domain.repository.io.AccountTransferQuery;
import org.test.project.bankaccount.domain.service.AccountCommandService;
import org.test.project.bankaccount.domain.service.impl.operation.AccountTransferCommandOperation;
import org.test.project.bankaccount.domain.service.impl.operation.WithdrawCommandOperation;

@AllArgsConstructor
public class AccountDomainCommandService implements AccountCommandService {

  private final CommandRepositoryAdapter<AccountAggregate, AccountQuery, Long, AccountCommand>
      withdrawCommandAdapter;

  private final CommandRepositoryAdapter<
          AccountTransferAggregate, AccountTransferQuery, Set<Long>, AccountTransferCommand>
      transferCommandAdapter;

  @Override
  public CompletableFuture<WithdrawResponse> withdraw(WithdrawRequest request) {
    return new WithdrawCommandOperation(withdrawCommandAdapter, request).executeCommand();
  }

  @Override
  public CompletableFuture<TransferResponse> transfer(TransferRequest request) {
    return new AccountTransferCommandOperation(transferCommandAdapter, request).executeCommand();
  }
}
