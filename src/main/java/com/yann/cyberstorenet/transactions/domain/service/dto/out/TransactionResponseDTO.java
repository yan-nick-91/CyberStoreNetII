package com.yann.cyberstorenet.transactions.domain.service.dto.out;

import java.math.BigDecimal;
import java.util.List;

public record TransactionResponseDTO(
        String ID,
        ClientResponseDTO client,
        DealerResponseDTO dealer,
        List<MaterialResponseDTO> material,
        BigDecimal totalPrice
) {
}
