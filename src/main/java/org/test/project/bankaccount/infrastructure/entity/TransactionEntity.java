package org.test.project.bankaccount.infrastructure.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.Immutable;
import org.test.project.bankaccount.domain.model.simple.TransactionType;

@Getter
@Builder(toBuilder = false)
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = true)
@Entity
@Immutable
@Table(name = "transaction")
public class TransactionEntity extends AuditableEntity {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  Long id;

  @ManyToOne(fetch = FetchType.EAGER)
  @JoinColumn(name = "account_id")
  AccountEntity account;

  @ManyToOne(fetch = FetchType.EAGER)
  @JoinColumn(name = "card_id")
  CardEntity card;

  BigDecimal amount;

  @Enumerated(EnumType.STRING)
  TransactionType type;

  String description;

  @Column(name = "transaction_date")
  LocalDateTime transactionDate;
}
