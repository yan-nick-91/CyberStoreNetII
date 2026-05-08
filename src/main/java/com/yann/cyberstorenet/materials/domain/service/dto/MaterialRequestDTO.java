package com.yann.cyberstorenet.materials.domain.service.dto;

import java.math.BigDecimal;

public record MaterialRequestDTO(
        String name,
        String type,
        BigDecimal price
) {
}
