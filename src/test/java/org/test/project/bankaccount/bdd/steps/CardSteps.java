package org.test.project.bankaccount.bdd.steps;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Given;
import java.time.LocalDate;
import java.util.Map;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.test.project.bankaccount.bdd.SpringIntegrationTest;
import org.test.project.bankaccount.domain.model.simple.CardType;
import org.test.project.bankaccount.infrastructure.entity.AccountEntity;
import org.test.project.bankaccount.infrastructure.entity.CardEntity;
import org.test.project.bankaccount.infrastructure.entity.IdentifiableEntity;

public class CardSteps extends SpringIntegrationTest {

  private static final Logger logger = LoggerFactory.getLogger(CardSteps.class);

  @Given("the card {word} exists:")
  public void theCardExists(String cardName, DataTable dataTable) {
    Map<String, String> fields = dataTable.asMap(String.class, String.class);

    AccountEntity existingAccount =
        Optional.ofNullable(fields.get("account"))
            .map(testContext::getEntityByName)
            .map(IdentifiableEntity::getId)
            .flatMap(accountRepository::findById)
            .orElseThrow(
                () ->
                    new IllegalArgumentException(
                        "Account with id %s does not exist. Cannot insert card."
                            .formatted(fields.get("accountId"))));
    CardEntity newEntity = mapToEntity(existingAccount, fields);

    CardEntity persistedEntity = cardRepository.save(newEntity);
    testContext.putEntity(cardName, persistedEntity);
    logger.info("Created card entity with Id {}", persistedEntity.getId());
  }

  public static CardEntity mapToEntity(AccountEntity existingAccount, Map<String, String> fields) {
    return CardEntity.builder()
        .account(existingAccount)
        .cardNumber(fields.get("number"))
        .cardType(CardType.valueOf(fields.get("type")))
        .expirationDate(LocalDate.parse(fields.get("expirationDate")))
        .active(Boolean.parseBoolean(fields.get("active")))
        .build();
  }
}
