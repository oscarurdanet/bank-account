package org.test.project.bankaccount.domain.repository.adapter;

import jakarta.transaction.Transactional;
import java.util.concurrent.CompletableFuture;
import org.test.project.bankaccount.domain.framework.outgoing.CommandRepositoryAdapter;
import org.test.project.bankaccount.domain.model.aggregate.AccountAggregate;
import org.test.project.bankaccount.domain.repository.io.AccountCommand;
import org.test.project.bankaccount.domain.repository.io.AccountQuery;
import org.test.project.bankaccount.infrastructure.repository.AccountRepository;
import org.test.project.bankaccount.infrastructure.repository.CardRepository;

public class AccountJPACommandAdapter extends AccountJPAQueryAdapter
    implements CommandRepositoryAdapter<AccountAggregate, AccountQuery, Long, AccountCommand> {

  public AccountJPACommandAdapter(
      AccountRepository accountRepository, CardRepository cardRepository) {
    super(accountRepository, cardRepository);
  }

  @Override
  @Transactional
  public CompletableFuture<Long> write(AccountCommand writeCommand) {
    AccountAggregate aggregateRoot = writeCommand.getAggregateRoot();
    accountRepository.save(aggregateRoot.getAccount());
    return CompletableFuture.completedFuture(aggregateRoot.getAccount().getId());
  }
}
