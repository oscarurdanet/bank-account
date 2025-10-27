package org.test.project.bankaccount.controller;

import java.util.concurrent.ExecutionException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.test.project.bankaccount.controller.dto.WithdrawRequest;
import org.test.project.bankaccount.controller.dto.WithdrawResponse;
import org.test.project.bankaccount.domain.repository.adapter.AccountJPACommandAdapter;
import org.test.project.bankaccount.domain.repository.adapter.AccountTransferJPACommandAdapter;
import org.test.project.bankaccount.domain.service.AccountCommandService;
import org.test.project.bankaccount.domain.service.impl.AccountDomainCommandService;
import org.test.project.bankaccount.infrastructure.repository.AccountRepository;
import org.test.project.bankaccount.infrastructure.repository.CardRepository;

@Slf4j
@RestController
@RequestMapping(value = "/v1/card")
public class CardController {

  private final AccountCommandService commandService;

  public CardController(AccountRepository accountRepository, CardRepository cardRepository) {
    this.commandService =
        new AccountDomainCommandService(
            new AccountJPACommandAdapter(accountRepository, cardRepository),
            new AccountTransferJPACommandAdapter(accountRepository));
  }

  @PostMapping("/withdraw")
  public ResponseEntity<WithdrawResponse> withdraw(@RequestBody WithdrawRequest request)
      throws ExecutionException, InterruptedException {

    log.debug("Withdrawing amount {} with card {}", request.getAmount(), request.getCardId());
    return ResponseEntity.ok(commandService.withdraw(request).get());
  }
}
