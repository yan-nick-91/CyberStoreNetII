package com.yann.cyberstorenet.materials.domain.service.mapper;

import com.yann.cyberstorenet.materials.domain.model.Material;
import com.yann.cyberstorenet.materials.domain.service.dto.MaterialResponseDTO;

public class DomainMaterialMapper {
    public static MaterialResponseDTO toResponseDTO(Material material) {
        return new MaterialResponseDTO(
                material.getID().toString(), material.getName().getValue(),
                material.getType().name(), material.getPrice().getValue());
    }
}
