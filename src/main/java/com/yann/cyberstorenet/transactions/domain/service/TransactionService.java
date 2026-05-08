package com.yann.cyberstorenet.transactions.domain.service;

import com.yann.cyberstorenet.transactions.domain.service.dto.in.TransactionRequestDTO;
import com.yann.cyberstorenet.transactions.domain.service.dto.out.TransactionResponseDTO;

import java.util.List;

public interface TransactionService {
    String createTransaction(TransactionRequestDTO dto);
    TransactionResponseDTO findTransaction(String id);
    List<TransactionResponseDTO> findListOfTransactions();
}
