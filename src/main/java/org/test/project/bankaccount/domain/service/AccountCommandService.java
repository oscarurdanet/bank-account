package org.test.project.bankaccount.domain.service;

import java.util.concurrent.CompletableFuture;
import org.test.project.bankaccount.controller.dto.TransferRequest;
import org.test.project.bankaccount.controller.dto.TransferResponse;
import org.test.project.bankaccount.controller.dto.WithdrawRequest;
import org.test.project.bankaccount.controller.dto.WithdrawResponse;

public interface AccountCommandService {

  CompletableFuture<WithdrawResponse> withdraw(WithdrawRequest request);

  CompletableFuture<TransferResponse> transfer(TransferRequest request);
}
