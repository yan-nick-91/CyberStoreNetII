package com.yann.cyberstorenet.materials.infrastructure.persistence;

import com.yann.cyberstorenet.materials.domain.model.Material;
import com.yann.cyberstorenet.materials.domain.model.vo.MaterialID;
import com.yann.cyberstorenet.materials.domain.repository.MaterialRepository;
import com.yann.cyberstorenet.materials.infrastructure.mapper.MaterialMapper;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
public class PostgresDBMaterialRepository implements MaterialRepository {
    private final SpringDataMaterialRepository materialRepository;

    public PostgresDBMaterialRepository(SpringDataMaterialRepository materialRepository) {
        this.materialRepository = materialRepository;
    }

    @Override
    public void save(Material material) {
        materialRepository.save(MaterialMapper.toEntity(material));
    }

    @Override
    public Optional<Material> findById(MaterialID id) {
        return materialRepository.findById(id.getValue())
                                 .map(MaterialMapper::toDomain);
    }

    @Override
    public List<Material> findAll() {
        return materialRepository.findAll()
                                 .stream()
                                 .map(MaterialMapper::toDomain)
                                 .toList();
    }
}
