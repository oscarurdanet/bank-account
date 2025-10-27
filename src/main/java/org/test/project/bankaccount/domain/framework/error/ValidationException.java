package org.test.project.bankaccount.domain.framework.error;

public class ValidationException extends RuntimeException {

  public ValidationException(String message) {
    super(message);
  }
}
