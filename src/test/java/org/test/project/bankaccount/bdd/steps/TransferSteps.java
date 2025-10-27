package org.test.project.bankaccount.bdd.steps;

import io.cucumber.java.en.When;
import java.math.BigDecimal;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.test.project.bankaccount.bdd.SpringIntegrationTest;
import org.test.project.bankaccount.controller.dto.TransferRequest;

public class TransferSteps extends SpringIntegrationTest {

  private static final Logger logger = LoggerFactory.getLogger(TransferSteps.class);

  public static final String ENDPOINT_TRANSFER = "/v1/account/transfer";

  @When("user {word} transfers EUR {string} from account {word} to account {word}")
  public void transferBetweenAccounts(
      String userName, String amount, String fromAccountName, String toAccountName) {

    TransferRequest requestBody =
        TransferRequest.builder()
            .fromAccount(testContext.getEntityByName(fromAccountName).getId())
            .toAccount(testContext.getEntityByName(toAccountName).getId())
            .amount(new BigDecimal(amount))
            .build();
    HttpHeaders headers = new HttpHeaders();
    headers.setBasicAuth(userName, "password");
    HttpEntity<TransferRequest> requestEntity = new HttpEntity<>(requestBody, headers);
    ResponseEntity<?> response =
        restTemplate.exchange(ENDPOINT_TRANSFER, HttpMethod.POST, requestEntity, Object.class);
    testContext.setLastResponse(response);
  }
}
