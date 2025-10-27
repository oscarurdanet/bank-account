package org.test.project.bankaccount.bdd.steps;

import static org.assertj.core.api.Assertions.assertThat;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import java.math.BigDecimal;
import java.util.Map;
import java.util.Optional;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.test.project.bankaccount.bdd.SpringIntegrationTest;
import org.test.project.bankaccount.bdd.TestContext;
import org.test.project.bankaccount.domain.model.simple.AccountCurrency;
import org.test.project.bankaccount.domain.model.simple.AccountStatus;
import org.test.project.bankaccount.domain.model.simple.AccountType;
import org.test.project.bankaccount.infrastructure.entity.AccountEntity;
import org.test.project.bankaccount.infrastructure.entity.IdentifiableEntity;

@RequiredArgsConstructor
public class AccountSteps extends SpringIntegrationTest {

  private static final Logger logger = LoggerFactory.getLogger(AccountSteps.class);

  private final TestContext testContext;

  @Given("the account {word} exists:")
  public void theAccountExists(String accountName, DataTable dataTable) {
    Map<String, String> fields = dataTable.asMap(String.class, String.class);

    AccountEntity newEntity = mapToEntity(fields);

    AccountEntity persistedEntity = accountRepository.save(newEntity);
    testContext.putEntity(accountName, persistedEntity);
    logger.info("Created account entity with Id {}", persistedEntity.getId());
  }

  @Then("expect the account {word} is updated with new balance of EUR {string}")
  public void expectTheAccountIsUpdatedWithNewBalance(String accountName, String expectedBalance) {

    AccountEntity existingAccount =
        Optional.ofNullable(accountName)
            .map(testContext::getEntityByName)
            .map(IdentifiableEntity::getId)
            .flatMap(accountRepository::findById)
            .orElseThrow(
                () ->
                    new IllegalArgumentException(
                        "Account with name %s does not exist.".formatted(accountName)));

    assertThat(existingAccount.getBalance()).isEqualTo(new BigDecimal(expectedBalance));
  }

  public static AccountEntity mapToEntity(Map<String, String> fields) {
    return AccountEntity.builder()
        .iban(fields.get("iban"))
        .owner(fields.get("owner"))
        .email(fields.get("email"))
        .type(AccountType.valueOf(fields.get("type")))
        .status(AccountStatus.valueOf(fields.get("status")))
        .currency(AccountCurrency.valueOf(fields.get("currency")))
        .balance(new BigDecimal(fields.get("balance")))
        .build();
  }
}
