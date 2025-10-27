package org.test.project.bankaccount.controller.dto;

import java.util.Set;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class TransferResponse {
  private Set<Long> transactionIds;
}
