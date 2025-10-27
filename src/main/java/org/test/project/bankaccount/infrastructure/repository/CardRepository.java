package org.test.project.bankaccount.infrastructure.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.test.project.bankaccount.infrastructure.entity.CardEntity;

@Repository
public interface CardRepository extends JpaRepository<CardEntity, Long> {}
