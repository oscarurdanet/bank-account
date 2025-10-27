package org.test.project.bankaccount.bdd.steps;

import static org.assertj.core.api.Assertions.assertThat;

import com.fasterxml.jackson.databind.ObjectMapper;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import java.math.BigDecimal;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.*;
import org.test.project.bankaccount.bdd.SpringIntegrationTest;
import org.test.project.bankaccount.controller.dto.DomainError;
import org.test.project.bankaccount.controller.dto.WithdrawRequest;

@RequiredArgsConstructor
public class WithdrawSteps extends SpringIntegrationTest {

  private static final Logger logger = LoggerFactory.getLogger(WithdrawSteps.class);

  public static final String ENDPOINT_WITHDRAW = "/v1/card/withdraw";

  @When("user {word} withdraws EUR {string} from the account using the card {word}")
  public void withdrawFromAccountUsingCard(String userName, String amount, String cardName) {

    WithdrawRequest requestBody =
        WithdrawRequest.builder()
            .cardId(testContext.getEntityByName(cardName).getId())
            .amount(new BigDecimal(amount))
            .build();
    HttpHeaders headers = new HttpHeaders();
    headers.setBasicAuth(userName, "password");
    HttpEntity<WithdrawRequest> requestEntity = new HttpEntity<>(requestBody, headers);
    ResponseEntity<?> response =
        restTemplate.exchange(ENDPOINT_WITHDRAW, HttpMethod.POST, requestEntity, Object.class);
    testContext.setLastResponse(response);
  }

  @Then("expect the response is ok")
  public void expectTheResponseIsOk() {
    ResponseEntity<?> response = testContext.getLastResponse();
    assertThat(response.getStatusCode().value()).isEqualTo(HttpStatus.OK.value());
  }

  @Then("expect the response is an error with message {string}")
  public void expectResponseIsAnErrorWithMessage(String message) {
    ResponseEntity<?> response = testContext.getLastResponse();
    assertThat(response.getStatusCode().is4xxClientError()).isTrue();
    DomainError error = new ObjectMapper().convertValue(response.getBody(), DomainError.class);
    assertThat(error).extracting(DomainError::getMessage).isEqualTo(message);
  }
}
