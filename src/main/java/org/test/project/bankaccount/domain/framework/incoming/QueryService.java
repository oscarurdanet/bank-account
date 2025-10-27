package org.test.project.bankaccount.domain.framework.incoming;

import org.test.project.bankaccount.domain.framework.object.AggregateRoot;
import org.test.project.bankaccount.domain.framework.outgoing.QueryRepositoryAdapter;
import org.test.project.bankaccount.domain.framework.outgoing.ReadCommand;

public abstract class QueryService<
        QR extends QueryRepositoryAdapter<AR, RC>,
        AR extends AggregateRoot<AR>,
        RC extends ReadCommand>
    extends DomainService<QR> {

  public QueryService(QR repositoryAdapter) {
    super(repositoryAdapter);
  }
}
