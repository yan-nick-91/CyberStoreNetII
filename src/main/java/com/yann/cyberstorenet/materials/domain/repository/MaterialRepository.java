package com.yann.cyberstorenet.materials.domain.repository;

import com.yann.cyberstorenet.materials.domain.model.Material;
import com.yann.cyberstorenet.materials.domain.model.vo.MaterialID;

import java.util.List;
import java.util.Optional;

public interface MaterialRepository {
    void save(Material material);

    Optional<Material> findById(MaterialID id);

    List<Material> findAll();
}
