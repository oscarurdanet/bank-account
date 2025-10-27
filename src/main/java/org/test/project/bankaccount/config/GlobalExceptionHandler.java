package org.test.project.bankaccount.config;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.test.project.bankaccount.controller.dto.DomainError;
import org.test.project.bankaccount.domain.framework.error.RepositoryException;
import org.test.project.bankaccount.domain.framework.error.ValidationException;

@ControllerAdvice
public class GlobalExceptionHandler {

  @ExceptionHandler(ValidationException.class)
  public ResponseEntity<DomainError> handleValidations(ValidationException ex) {
    return ResponseEntity.status(HttpStatus.BAD_REQUEST)
        .body(DomainError.builder().type("VALIDATION_ERROR").message(ex.getMessage()).build());
  }

  @ExceptionHandler(RepositoryException.class)
  public ResponseEntity<DomainError> handleRepository(RepositoryException ex) {
    return ResponseEntity.status(HttpStatus.BAD_REQUEST)
        .body(DomainError.builder().type("REPOSITORY_ERROR").message(ex.getMessage()).build());
  }
}
