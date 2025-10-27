package org.test.project.bankaccount.domain.repository.adapter;

import java.util.concurrent.CompletableFuture;
import lombok.RequiredArgsConstructor;
import org.test.project.bankaccount.domain.framework.error.RepositoryException;
import org.test.project.bankaccount.domain.framework.outgoing.QueryRepositoryAdapter;
import org.test.project.bankaccount.domain.model.aggregate.AccountAggregate;
import org.test.project.bankaccount.domain.repository.io.AccountQuery;
import org.test.project.bankaccount.infrastructure.entity.AccountEntity;
import org.test.project.bankaccount.infrastructure.entity.CardEntity;
import org.test.project.bankaccount.infrastructure.repository.AccountRepository;
import org.test.project.bankaccount.infrastructure.repository.CardRepository;

@RequiredArgsConstructor
public class AccountJPAQueryAdapter
    implements QueryRepositoryAdapter<AccountAggregate, AccountQuery> {

  protected final AccountRepository accountRepository;
  protected final CardRepository cardRepository;

  @Override
  public CompletableFuture<AccountAggregate> read(AccountQuery readCommand) {

    if (readCommand.getByCardId() != null) {
      CardEntity cardEntity = cardRepository.findById(readCommand.getByCardId()).orElseThrow();
      return CompletableFuture.completedFuture(new AccountAggregate(cardEntity));
    }
    if (readCommand.getByAccountId() != null) {
      AccountEntity accountEntity =
          accountRepository.findById(readCommand.getByAccountId()).orElseThrow();
      return CompletableFuture.completedFuture(new AccountAggregate(accountEntity));
    }
    return CompletableFuture.failedFuture(
        new RepositoryException("No valid query parameters provided"));
  }
}
