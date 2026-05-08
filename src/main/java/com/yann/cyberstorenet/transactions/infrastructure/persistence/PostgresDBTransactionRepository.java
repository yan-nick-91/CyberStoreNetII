package com.yann.cyberstorenet.transactions.infrastructure.persistence;

import com.yann.cyberstorenet.transactions.domain.model.Transaction;
import com.yann.cyberstorenet.transactions.domain.model.vo.TransactionID;
import com.yann.cyberstorenet.transactions.domain.repository.TransactionRepository;
import com.yann.cyberstorenet.transactions.infrastructure.mappers.TransactionMapper;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
public class PostgresDBTransactionRepository implements TransactionRepository {
    private final SpringDataTransactionRepository transactionRepository;

    public PostgresDBTransactionRepository(SpringDataTransactionRepository transactionRepository) {
        this.transactionRepository = transactionRepository;
    }

    @Override
    public void save(Transaction transaction) {
        transactionRepository.save(TransactionMapper.toEntity(transaction));
    }

    @Override
    public Optional<Transaction> findById(TransactionID id) {
        return transactionRepository.findById(id.getValue())
                                    .map(TransactionMapper::toDomain);
    }

    @Override
    public List<Transaction> findAll() {
        return transactionRepository.findAll()
                                    .stream()
                                    .map(TransactionMapper::toDomain)
                                    .toList();
    }
}
