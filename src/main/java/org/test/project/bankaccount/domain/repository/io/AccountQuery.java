package org.test.project.bankaccount.domain.repository.io;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Value;
import org.test.project.bankaccount.domain.framework.outgoing.ReadCommand;

@Value
@EqualsAndHashCode(callSuper = true)
@Builder
public class AccountQuery extends ReadCommand {

  Long byAccountId;
  Long byCardId;
}
