package com.yann.cyberstorenet.users.infrastructure.mappers;

import com.yann.cyberstorenet.materials.domain.model.vo.MaterialID;
import com.yann.cyberstorenet.materials.domain.model.vo.MaterialName;
import com.yann.cyberstorenet.materials.domain.model.vo.MaterialPrice;
import com.yann.cyberstorenet.users.domain.model.Material;
import com.yann.cyberstorenet.users.infrastructure.entity.MaterialEntity;

import java.util.List;

public class MaterialMapper {
    public static MaterialEntity toEntity(Material domain) {
        return new MaterialEntity(domain.getID().getValue(), domain.getName().getValue(),
                domain.getType(), domain.getPrice().getValue());
    }

    public static List<MaterialEntity> toEntities(List<Material> domains) {
        return domains.stream().map(MaterialMapper::toEntity).toList();
    }

    public static Material toDomain(MaterialEntity entity) {
        return Material.of(MaterialID.fromString(entity.getID().toString()),
                MaterialName.fromString(entity.getName()), entity.getType(),
                MaterialPrice.of(entity.getPrice()));
    }

    public static List<Material> toDomains(List<MaterialEntity> entities) {
        return entities.stream().map(MaterialMapper::toDomain).toList();
    }
}
