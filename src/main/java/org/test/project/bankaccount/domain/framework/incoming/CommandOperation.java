package org.test.project.bankaccount.domain.framework.incoming;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionStage;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import lombok.extern.slf4j.Slf4j;
import org.test.project.bankaccount.domain.framework.object.AggregateRoot;
import org.test.project.bankaccount.domain.framework.outgoing.CommandRepositoryAdapter;
import org.test.project.bankaccount.domain.framework.outgoing.ReadCommand;
import org.test.project.bankaccount.domain.framework.outgoing.WriteCommand;

/**
 * A Command Service is a Domain service that handles Command operations on Aggregate Roots. It must
 * first read the Aggregate Root, then executes the business operation, and finally writes back the
 * updated Aggregate Root.
 *
 * @param <WR> the type of the write result returned by the repository adapter
 * @param <RQ> the type of the request object
 * @param <RS> the type of the response returned after executing the command
 */
@Slf4j
public abstract class CommandOperation<
        CR extends CommandRepositoryAdapter<AR, RC, WR, WC>,
        AR extends AggregateRoot<AR>,
        RC extends ReadCommand,
        WC extends WriteCommand<AR>,
        WR,
        RQ,
        RS>
    extends DomainService<CR> {

  @Setter
  @Accessors(chain = true)
  @Getter
  private AR aggregate;

  protected final RQ request;

  protected abstract RC buildReadCommand();

  protected abstract AR executeOperation(AR aggregate);

  protected abstract WC buildWriteCommand(AR aggregate);

  protected abstract RS mapToResponse(WR writeResult);

  public CommandOperation(CR repositoryAdapter, RQ request) {
    super(repositoryAdapter);
    this.request = request;
  }

  public CompletableFuture<RS> executeCommand() {
    return this.readAggregate()
        .thenApply(this::executeOperation)
        .thenApply(AR::validate)
        .thenCompose(this::writeAggregate)
        .thenApply(this::mapToResponse)
        .exceptionallyCompose(CommandOperation::handleException);
  }

  private CompletableFuture<AR> readAggregate() {
    return getRepositoryAdapter()
        .read(buildReadCommand())
        .thenApply(this::setAggregate)
        .thenApply(unused -> this.getAggregate());
  }

  private CompletionStage<WR> writeAggregate(AR aggregate) {
    return getRepositoryAdapter().write(buildWriteCommand(aggregate));
  }

  private static <RS> CompletionStage<RS> handleException(Throwable ex) {
    log.error("Unexpected exception during domain operation lifecycle", ex);
    return CompletableFuture.failedFuture(ex);
  }
}
