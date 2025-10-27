package org.test.project.bankaccount.domain.service.impl;

import java.util.concurrent.CompletableFuture;
import org.test.project.bankaccount.controller.dto.BalanceResponse;
import org.test.project.bankaccount.domain.framework.incoming.QueryService;
import org.test.project.bankaccount.domain.framework.outgoing.QueryRepositoryAdapter;
import org.test.project.bankaccount.domain.model.aggregate.AccountAggregate;
import org.test.project.bankaccount.domain.repository.adapter.AccountJPAQueryAdapter;
import org.test.project.bankaccount.domain.repository.io.AccountQuery;
import org.test.project.bankaccount.domain.service.AccountQueryService;

public class AccountDomainQueryService
    extends QueryService<
        QueryRepositoryAdapter<AccountAggregate, AccountQuery>, AccountAggregate, AccountQuery>
    implements AccountQueryService {

  public AccountDomainQueryService(AccountJPAQueryAdapter repositoryAdapter) {
    super(repositoryAdapter);
  }

  @Override
  public CompletableFuture<BalanceResponse> getBalance(Long accountId) {
    AccountQuery readCommand = AccountQuery.builder().byAccountId(accountId).build();
    return super.getRepositoryAdapter().read(readCommand).thenApply(this::toBalanceResponse);
  }

  private BalanceResponse toBalanceResponse(AccountAggregate aggregate) {
    return BalanceResponse.builder()
        .accountId(aggregate.getAccount().getId())
        .balance(aggregate.getAccount().getBalance())
        .build();
  }
}
