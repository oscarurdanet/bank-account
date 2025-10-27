package org.test.project.bankaccount.controller.dto;

import java.math.BigDecimal;
import lombok.Builder;
import lombok.Value;

@Value
@Builder
public class BalanceResponse {
  Long accountId;
  BigDecimal balance;
}
