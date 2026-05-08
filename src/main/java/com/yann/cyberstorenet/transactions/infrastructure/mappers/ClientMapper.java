package com.yann.cyberstorenet.transactions.infrastructure.mappers;

import com.yann.cyberstorenet.transactions.domain.model.Client;
import com.yann.cyberstorenet.transactions.domain.model.vo.Alias;
import com.yann.cyberstorenet.transactions.domain.model.vo.UserID;
import com.yann.cyberstorenet.transactions.infrastructure.entity.ClientEntity;

public class ClientMapper {
    public static ClientEntity toEntity(Client domain) {
        return new ClientEntity(domain.getID().getValue(), domain.getAlias().getValue());
    }

    public static Client toDomain(ClientEntity entity) {
        return Client.of(UserID.fromString(entity.getID().toString()), Alias.fromString(entity.getAlias()));
    }
}
