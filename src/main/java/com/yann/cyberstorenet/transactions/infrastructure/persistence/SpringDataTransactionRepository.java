package com.yann.cyberstorenet.transactions.infrastructure.persistence;

import com.yann.cyberstorenet.transactions.infrastructure.entity.TransactionEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface SpringDataTransactionRepository extends JpaRepository<TransactionEntity, UUID> {
}
