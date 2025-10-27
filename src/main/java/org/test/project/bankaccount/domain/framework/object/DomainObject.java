package org.test.project.bankaccount.domain.framework.object;

import org.test.project.bankaccount.domain.framework.error.ValidationException;

public abstract class DomainObject<T> {

  public abstract T validate() throws ValidationException;
}
