package org.test.project.bankaccount.controller.dto;

import java.math.BigDecimal;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class WithdrawRequest {
  private Long cardId;
  private BigDecimal amount;
}
