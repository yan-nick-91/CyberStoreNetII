package com.yann.cyberstorenet.transactions.infrastructure.mappers;

import com.yann.cyberstorenet.transactions.infrastructure.entity.DealerEntity;
import com.yann.cyberstorenet.transactions.domain.model.Dealer;

public class DealerMapper {
    public static DealerEntity toEntity(Dealer domain) {
        return new DealerEntity(domain.getID().getValue(), domain.getAlias().getValue());
    }
}
