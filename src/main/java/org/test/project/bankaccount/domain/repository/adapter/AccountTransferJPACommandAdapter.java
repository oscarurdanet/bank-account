package org.test.project.bankaccount.domain.repository.adapter;

import java.util.Set;
import java.util.concurrent.CompletableFuture;
import org.test.project.bankaccount.domain.framework.error.RepositoryException;
import org.test.project.bankaccount.domain.framework.outgoing.CommandRepositoryAdapter;
import org.test.project.bankaccount.domain.model.aggregate.AccountTransferAggregate;
import org.test.project.bankaccount.domain.repository.io.AccountTransferCommand;
import org.test.project.bankaccount.domain.repository.io.AccountTransferQuery;
import org.test.project.bankaccount.infrastructure.entity.AccountEntity;
import org.test.project.bankaccount.infrastructure.repository.AccountRepository;

public class AccountTransferJPACommandAdapter
    implements CommandRepositoryAdapter<
        AccountTransferAggregate, AccountTransferQuery, Set<Long>, AccountTransferCommand> {

  // JPA repository
  protected final AccountRepository accountRepository;

  public AccountTransferJPACommandAdapter(AccountRepository accountRepository) {
    this.accountRepository = accountRepository;
  }

  @Override
  public CompletableFuture<AccountTransferAggregate> read(AccountTransferQuery readCommand) {
    AccountEntity fromAccountEntity =
        accountRepository
            .findById(readCommand.getFromAccountId())
            .orElseThrow(() -> new RepositoryException("From account not found"));

    AccountEntity toAccountEntity =
        accountRepository
            .findById(readCommand.getToAccountId())
            .orElseThrow(() -> new RepositoryException("To account not found"));
    return CompletableFuture.completedFuture(
        new AccountTransferAggregate(fromAccountEntity, toAccountEntity));
  }

  @Override
  public CompletableFuture<Set<Long>> write(AccountTransferCommand writeCommand) {
    AccountTransferAggregate aggregateRoot = writeCommand.getAggregateRoot();
    AccountEntity persistedFromAccount = accountRepository.save(aggregateRoot.getFromAccount());
    AccountEntity persistedToAccount = accountRepository.save(aggregateRoot.getToAccount());
    // TODO: return persisted transaction ids...
    return CompletableFuture.completedFuture(
        Set.of(persistedFromAccount.getId(), persistedToAccount.getId()));
  }
}
