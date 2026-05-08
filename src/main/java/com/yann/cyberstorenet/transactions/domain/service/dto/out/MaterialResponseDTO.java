package com.yann.cyberstorenet.transactions.domain.service.dto.out;

import java.math.BigDecimal;

public record MaterialResponseDTO(
        String ID,
        String name,
        String type,
        Integer quantity,
        BigDecimal price
) {
}
