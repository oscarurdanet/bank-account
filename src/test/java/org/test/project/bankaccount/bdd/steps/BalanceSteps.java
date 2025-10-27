package org.test.project.bankaccount.bdd.steps;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import java.math.BigDecimal;
import java.util.Optional;
import lombok.RequiredArgsConstructor;
import org.assertj.core.api.Assertions;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.*;
import org.test.project.bankaccount.bdd.SpringIntegrationTest;
import org.test.project.bankaccount.controller.dto.BalanceResponse;
import org.test.project.bankaccount.infrastructure.entity.IdentifiableEntity;

@RequiredArgsConstructor
public class BalanceSteps extends SpringIntegrationTest {

  private static final Logger logger = LoggerFactory.getLogger(BalanceSteps.class);

  public static final String ENDPOINT_BALANCE = "/v1/account/%s/balance";

  @When("user {word} requests the balance of the account {word}")
  public void viewBalanceOfAccount(String userName, String accountName) {

    Long accountId =
        Optional.ofNullable(accountName)
            .map(testContext::getEntityByName)
            .map(IdentifiableEntity::getId)
            .orElseThrow(
                () ->
                    new IllegalArgumentException(
                        "Account with id %s does not exist.".formatted(accountName)));

    String url = ENDPOINT_BALANCE.formatted(accountId);
    HttpHeaders headers = new HttpHeaders();
    headers.setBasicAuth(userName, "password");
    ResponseEntity<BalanceResponse> response =
        restTemplate.exchange(
            url, HttpMethod.GET, new HttpEntity<>(headers), BalanceResponse.class);
    testContext.setLastResponse(response);
  }

  @Then("expect the response has an account balance of EUR {string}")
  public void theBalanceShouldBe(String expectedBalance) {
    ResponseEntity<?> response = testContext.getLastResponse();
    Assertions.assertThat(response.getStatusCode().value()).isEqualTo(HttpStatus.OK.value());
    Assertions.assertThat(response.getBody())
        .isNotNull()
        .extracting(BalanceResponse.class::cast)
        .extracting(BalanceResponse::getBalance)
        .isNotNull()
        .isEqualTo(new BigDecimal(expectedBalance));
  }
}
