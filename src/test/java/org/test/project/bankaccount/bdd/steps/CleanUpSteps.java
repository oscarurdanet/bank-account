package org.test.project.bankaccount.bdd.steps;

import io.cucumber.java.Before;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.test.project.bankaccount.bdd.SpringIntegrationTest;

public class CleanUpSteps extends SpringIntegrationTest {

  @Autowired private JdbcTemplate jdbcTemplate;

  @Before
  public void cleanDatabase() {
    jdbcTemplate.execute("DELETE FROM transaction");
    jdbcTemplate.execute("DELETE FROM card");
    jdbcTemplate.execute("DELETE FROM account");
    testContext.clean();
  }
}
