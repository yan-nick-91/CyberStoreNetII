package com.yann.cyberstorenet.materials.infrastructure.persistence;

import com.yann.cyberstorenet.materials.infrastructure.entity.MaterialEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface SpringDataMaterialRepository extends JpaRepository<MaterialEntity, UUID> {
}
