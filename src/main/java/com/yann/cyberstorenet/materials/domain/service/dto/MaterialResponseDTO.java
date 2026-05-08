package com.yann.cyberstorenet.materials.domain.service.dto;

import java.math.BigDecimal;

public record MaterialResponseDTO(
        String ID,
        String name,
        String type,
        BigDecimal price
) {
}
