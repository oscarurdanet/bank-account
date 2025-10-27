package org.test.project.bankaccount.bdd;

import io.cucumber.spring.CucumberContextConfiguration;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.test.project.bankaccount.infrastructure.repository.AccountRepository;
import org.test.project.bankaccount.infrastructure.repository.CardRepository;
import org.test.project.bankaccount.infrastructure.repository.TransactionRepository;

@CucumberContextConfiguration
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
public class SpringIntegrationTest {

  @Autowired protected AccountRepository accountRepository;
  @Autowired protected CardRepository cardRepository;
  @Autowired protected TransactionRepository transactionRepository;
  @Autowired protected TestContext testContext;
  @Autowired protected TestRestTemplate restTemplate;
}
