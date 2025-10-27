package org.test.project.bankaccount;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication
@EnableJpaRepositories("org.test.project.bankaccount.infrastructure")
public class BankAccountApplication {

  public static void main(String[] args) {
    SpringApplication.run(BankAccountApplication.class, args);
  }
}
