package com.yann.cyberstorenet.users.infrastructure.mappers;

import com.yann.cyberstorenet.users.domain.model.Client;
import com.yann.cyberstorenet.users.domain.model.vo.Alias;
import com.yann.cyberstorenet.users.domain.model.vo.UserID;
import com.yann.cyberstorenet.users.infrastructure.entity.ClientEntity;

import java.util.List;

public class ClientMapper {
    public static ClientEntity toEntity(Client domain) {
        return new ClientEntity(domain.getID().getValue(), domain.getAlias().getValue(), domain.getRole());
    }

    public static List<ClientEntity> toEntities(List<Client> domains) {
        return domains.stream().map(ClientMapper::toEntity).toList();
    }

    public static Client toDomain(ClientEntity entity) {
        return Client.of(UserID.fromString(entity.getID().toString()), Alias.fromString(entity.getAlias()));
    }

    public static List<Client> toDomains(List<ClientEntity> entities) {
        return entities.stream().map(ClientMapper::toDomain).toList();
    }
}
