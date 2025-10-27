package org.test.project.bankaccount.domain.service;

import java.util.concurrent.CompletableFuture;
import org.test.project.bankaccount.controller.dto.BalanceResponse;

public interface AccountQueryService {

  CompletableFuture<BalanceResponse> getBalance(Long accountId);
}
