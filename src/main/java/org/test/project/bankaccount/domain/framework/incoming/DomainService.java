package org.test.project.bankaccount.domain.framework.incoming;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.test.project.bankaccount.domain.framework.outgoing.RepositoryAdapter;

@Getter
@RequiredArgsConstructor
public abstract class DomainService<RA extends RepositoryAdapter> {

  private final RA repositoryAdapter;
}
