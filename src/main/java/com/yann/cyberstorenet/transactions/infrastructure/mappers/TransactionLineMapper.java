package com.yann.cyberstorenet.transactions.infrastructure.mappers;

import com.yann.cyberstorenet.transactions.domain.model.vo.TransactionLine;
import com.yann.cyberstorenet.transactions.infrastructure.entity.TransactionLineEntity;

import java.util.List;
import java.util.UUID;

public class TransactionLineMapper {
    public static TransactionLineEntity toEntityCreate(TransactionLine domain) {
        return new TransactionLineEntity(UUID.randomUUID(),
                MaterialMapper.toEntity(domain.getMaterial()),
                domain.getQuantity());
    }

    public static List<TransactionLineEntity> toEntitiesCreate(List<TransactionLine> domains) {
        return domains.stream()
                      .map(TransactionLineMapper::toEntityCreate)
                      .toList();
    }

    public static TransactionLine toDomain(TransactionLineEntity entity) {
        return TransactionLine.of(MaterialMapper.toDomain(entity.getMaterial()), entity.getQuantity());
    }

    public static List<TransactionLine> toDomains(List<TransactionLineEntity> entities) {
        return entities.stream().map(TransactionLineMapper::toDomain).toList();
    }
}
