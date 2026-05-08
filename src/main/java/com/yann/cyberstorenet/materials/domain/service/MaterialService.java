package com.yann.cyberstorenet.materials.domain.service;

import com.yann.cyberstorenet.materials.domain.service.dto.MaterialRequestDTO;
import com.yann.cyberstorenet.materials.domain.service.dto.MaterialResponseDTO;

import java.util.List;

public interface MaterialService {
    String addNewMaterial(MaterialRequestDTO dto);

    MaterialResponseDTO displayMaterial(String id);

    List<MaterialResponseDTO> displayListOfAvailableMaterials();
}
