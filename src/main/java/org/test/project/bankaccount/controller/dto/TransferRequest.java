package org.test.project.bankaccount.controller.dto;

import java.math.BigDecimal;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class TransferRequest {
  private Long fromAccount;
  private Long toAccount;
  private BigDecimal amount;
}
