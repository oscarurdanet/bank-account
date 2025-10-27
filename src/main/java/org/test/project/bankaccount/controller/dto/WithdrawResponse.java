package org.test.project.bankaccount.controller.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class WithdrawResponse {
  private Long transactionId;
}
