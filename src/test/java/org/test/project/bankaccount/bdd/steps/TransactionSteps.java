package org.test.project.bankaccount.bdd.steps;

import static org.assertj.core.api.Assertions.assertThat;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.test.project.bankaccount.bdd.SpringIntegrationTest;
import org.test.project.bankaccount.bdd.TestContext;
import org.test.project.bankaccount.domain.model.simple.TransactionType;
import org.test.project.bankaccount.infrastructure.entity.AccountEntity;
import org.test.project.bankaccount.infrastructure.entity.CardEntity;
import org.test.project.bankaccount.infrastructure.entity.IdentifiableEntity;
import org.test.project.bankaccount.infrastructure.entity.TransactionEntity;
import org.test.project.bankaccount.infrastructure.repository.AccountRepository;
import org.test.project.bankaccount.infrastructure.repository.CardRepository;
import org.test.project.bankaccount.infrastructure.repository.TransactionRepository;

@RequiredArgsConstructor
public class TransactionSteps extends SpringIntegrationTest {

  private static final Logger logger = LoggerFactory.getLogger(TransactionSteps.class);

  private final TransactionRepository transactionRepository;
  private final AccountRepository accountRepository;
  private final CardRepository cardRepository;
  private final TestContext testContext;

  @Given("the transaction {word} exists:")
  public void theTransactionExists(String transactionName, DataTable dataTable) {
    Map<String, String> fields = dataTable.asMap(String.class, String.class);

    AccountEntity existingAccount =
        Optional.ofNullable(fields.get("account"))
            .map(testContext::getEntityByName)
            .map(IdentifiableEntity::getId)
            .flatMap(accountRepository::findById)
            .orElseThrow(
                () ->
                    new IllegalArgumentException(
                        "Account with id %s does not exist. Cannot create transaction."
                            .formatted(fields.get("accountId"))));

    Optional<CardEntity> cardId =
        Optional.ofNullable(fields.get("card"))
            .map(testContext::getEntityByName)
            .map(IdentifiableEntity::getId)
            .flatMap(cardRepository::findById);

    TransactionEntity newEntity = mapToEntity(fields, existingAccount, cardId.orElse(null));

    TransactionEntity persistedEntity = transactionRepository.save(newEntity);
    testContext.putEntity(transactionName, persistedEntity);
    logger.info("Created transaction entity with Id {}", persistedEntity.getId());
  }

  @Then("expect a transaction is created in account {word} with:")
  public void expectATransactionIsCreated(String accountName, DataTable dataTable) {
    Map<String, String> expectedFields = dataTable.asMap(String.class, String.class);

    Optional<Long> expectedCard =
        Optional.ofNullable(expectedFields.get("card"))
            .map(testContext::getEntityByName)
            .map(IdentifiableEntity::getId);

    List<TransactionEntity> actualTransactions =
        transactionRepository.findAllByAccountId(testContext.getEntityByName(accountName).getId());
    assertThat(actualTransactions)
        .satisfiesOnlyOnce(
            actual -> assertTransaction(actual, expectedFields, expectedCard.orElse(null)));
  }

  public static TransactionEntity mapToEntity(
      Map<String, String> fields, AccountEntity existingAccount, CardEntity card) {
    return TransactionEntity.builder()
        .account(existingAccount)
        .card(card)
        .type(TransactionType.valueOf(fields.get("type")))
        .description(fields.get("description"))
        .amount(new BigDecimal(fields.get("amount")))
        .transactionDate(LocalDateTime.now())
        .build();
  }

  private static void assertTransaction(
      TransactionEntity transactionEntity,
      Map<String, String> expectedFields,
      Long expectedCardId) {
    assertThat(transactionEntity).isNotNull();
    assertThat(transactionEntity.getId()).isNotNull();
    if (expectedCardId != null) {
      assertThat(transactionEntity.getCard())
          .extracting(IdentifiableEntity::getId)
          .isEqualTo(expectedCardId);
    }
    assertThat(transactionEntity.getType())
        .isEqualTo(TransactionType.valueOf(expectedFields.get("type")));
    assertThat(transactionEntity.getAmount())
        .isEqualTo(new BigDecimal(expectedFields.get("amount")));
    assertThat(transactionEntity.getDescription()).isEqualTo(expectedFields.get("description"));
  }
}
