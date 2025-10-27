package org.test.project.bankaccount.domain.framework.outgoing;

import java.util.concurrent.CompletableFuture;
import org.test.project.bankaccount.domain.framework.object.AggregateRoot;

public interface CommandRepositoryAdapter<
        AR extends AggregateRoot<AR>, RC extends ReadCommand, WR, WC extends WriteCommand<AR>>
    extends QueryRepositoryAdapter<AR, RC> {

  CompletableFuture<WR> write(WC writeCommand);
}
