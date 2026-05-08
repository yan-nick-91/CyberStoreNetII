package com.yann.cyberstorenet.materials.infrastructure.mapper;

import com.yann.cyberstorenet.materials.domain.model.Material;
import com.yann.cyberstorenet.materials.domain.model.vo.MaterialID;
import com.yann.cyberstorenet.materials.domain.model.vo.MaterialName;
import com.yann.cyberstorenet.materials.domain.model.vo.MaterialPrice;
import com.yann.cyberstorenet.materials.infrastructure.entity.MaterialEntity;

public class MaterialMapper {
    public static MaterialEntity toEntity(Material domain) {
        return new MaterialEntity(domain.getID().getValue(), domain.getName().getValue(),
                domain.getType(), domain.getPrice().getValue());
    }

    public static Material toDomain(MaterialEntity entity) {
        return Material.of(MaterialID.fromString(entity.getID().toString()),
                MaterialName.fromString(entity.getName()), entity.getType(),
                MaterialPrice.of(entity.getPrice()));
    }
}
