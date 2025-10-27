package org.test.project.bankaccount.controller;

import java.util.concurrent.ExecutionException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.test.project.bankaccount.controller.dto.BalanceResponse;
import org.test.project.bankaccount.controller.dto.TransferRequest;
import org.test.project.bankaccount.controller.dto.TransferResponse;
import org.test.project.bankaccount.domain.repository.adapter.AccountJPACommandAdapter;
import org.test.project.bankaccount.domain.repository.adapter.AccountJPAQueryAdapter;
import org.test.project.bankaccount.domain.repository.adapter.AccountTransferJPACommandAdapter;
import org.test.project.bankaccount.domain.service.AccountCommandService;
import org.test.project.bankaccount.domain.service.AccountQueryService;
import org.test.project.bankaccount.domain.service.impl.AccountDomainCommandService;
import org.test.project.bankaccount.domain.service.impl.AccountDomainQueryService;
import org.test.project.bankaccount.infrastructure.repository.AccountRepository;
import org.test.project.bankaccount.infrastructure.repository.CardRepository;

@Slf4j
@RestController
@RequestMapping(value = "/v1/account", produces = "application/json")
class AccountController {

  private final AccountQueryService queryService;
  private final AccountCommandService commandService;

  AccountController(AccountRepository accountRepository, CardRepository cardRepository) {
    this.queryService =
        new AccountDomainQueryService(
            new AccountJPAQueryAdapter(accountRepository, cardRepository));

    this.commandService =
        new AccountDomainCommandService(
            new AccountJPACommandAdapter(accountRepository, cardRepository),
            new AccountTransferJPACommandAdapter(accountRepository));
  }

  @GetMapping("/{id}/balance")
  public ResponseEntity<BalanceResponse> getAccountBalance(@PathVariable("id") Long accountId)
      throws ExecutionException, InterruptedException {
    log.debug("Getting account balance for {}", accountId);

    BalanceResponse balanceResponse = queryService.getBalance(accountId).get();
    return ResponseEntity.ok(balanceResponse);
  }

  @PostMapping(value = "/transfer", consumes = "application/json")
  public ResponseEntity<TransferResponse> transfer(@RequestBody TransferRequest request)
      throws ExecutionException, InterruptedException {

    log.debug(
        "Transferring amount {} from account {} to account {}",
        request.getAmount(),
        request.getFromAccount(),
        request.getToAccount());
    return ResponseEntity.ok(commandService.transfer(request).get());
  }
}
