package org.test.project.bankaccount.domain.framework.outgoing;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.test.project.bankaccount.domain.framework.object.AggregateRoot;
import org.test.project.bankaccount.domain.framework.object.UserContext;

@Getter
@RequiredArgsConstructor
public abstract class WriteCommand<AR extends AggregateRoot> extends UserContext {

  private final AR aggregateRoot;
}
