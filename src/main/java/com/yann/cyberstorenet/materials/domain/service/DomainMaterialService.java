package com.yann.cyberstorenet.materials.domain.service;

import com.yann.cyberstorenet.materials.domain.exceptions.NotFoundException;
import com.yann.cyberstorenet.materials.domain.model.Material;
import com.yann.cyberstorenet.materials.domain.model.enums.MaterialType;
import com.yann.cyberstorenet.materials.domain.model.vo.MaterialID;
import com.yann.cyberstorenet.materials.domain.model.vo.MaterialName;
import com.yann.cyberstorenet.materials.domain.model.vo.MaterialPrice;
import com.yann.cyberstorenet.materials.domain.repository.MaterialRepository;
import com.yann.cyberstorenet.materials.domain.service.dto.MaterialRequestDTO;
import com.yann.cyberstorenet.materials.domain.service.dto.MaterialResponseDTO;
import com.yann.cyberstorenet.materials.domain.service.mapper.DomainMaterialMapper;

import java.util.List;

public class DomainMaterialService implements MaterialService {
    private final MaterialRepository materialRepository;

    public DomainMaterialService(MaterialRepository materialRepository) {
        this.materialRepository = materialRepository;
    }

    @Override
    public String addNewMaterial(MaterialRequestDTO dto) {
        MaterialName name = MaterialName.create(dto.name());
        MaterialType type = MaterialType.valueOf(dto.type().toUpperCase());
        MaterialPrice price = MaterialPrice.create(dto.price());
        Material material = Material.create(name, type, price);
        materialRepository.save(material);
        return material.getID().toString();
    }

    @Override
    public MaterialResponseDTO displayMaterial(String id) {
        Material material = materialRepository.findById(MaterialID.fromString(id))
                                              .orElseThrow(() -> new NotFoundException("Material nog found"));
        return DomainMaterialMapper.toResponseDTO(material);
    }

    @Override
    public List<MaterialResponseDTO> displayListOfAvailableMaterials() {
        return materialRepository.findAll()
                                 .stream()
                                 .map(DomainMaterialMapper::toResponseDTO)
                                 .toList();
    }
}
