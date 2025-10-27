package org.test.project.bankaccount.domain.framework.error;

public class RepositoryException extends RuntimeException {
  public RepositoryException(String message) {
    super(message);
  }
}
