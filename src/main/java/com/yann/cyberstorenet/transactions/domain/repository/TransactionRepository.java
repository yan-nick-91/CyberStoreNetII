package com.yann.cyberstorenet.transactions.domain.repository;

import com.yann.cyberstorenet.transactions.domain.model.Transaction;
import com.yann.cyberstorenet.transactions.domain.model.vo.TransactionID;

import java.util.List;
import java.util.Optional;

public interface TransactionRepository {
    void save(Transaction transaction);

    Optional<Transaction> findById(TransactionID id);

    List<Transaction> findAll();
}
