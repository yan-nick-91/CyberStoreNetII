package com.yann.cyberstorenet.transactions.domain.service.dto.in;

import java.util.List;

public record TransactionRequestDTO(
    String clientID,
    String dealerID,
    List<TransactionLineDTO> transactionLine
) {
    public record TransactionLineDTO(
            String materialID,
            int quantity
    ) {}
}
