package org.test.project.bankaccount.domain.framework.outgoing;

import java.util.concurrent.CompletableFuture;
import org.test.project.bankaccount.domain.framework.object.AggregateRoot;

public interface QueryRepositoryAdapter<AR extends AggregateRoot, RC extends ReadCommand>
    extends RepositoryAdapter {

  CompletableFuture<AR> read(RC readCommand);
}
