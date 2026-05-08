package com.yann.cyberstorenet.users.infrastructure.mappers;

import com.yann.cyberstorenet.users.domain.model.Dealer;
import com.yann.cyberstorenet.users.domain.model.vo.Alias;
import com.yann.cyberstorenet.users.domain.model.vo.UserID;
import com.yann.cyberstorenet.users.infrastructure.entity.ClientEntity;
import com.yann.cyberstorenet.users.infrastructure.entity.DealerEntity;
import com.yann.cyberstorenet.users.infrastructure.entity.MaterialEntity;

import java.util.List;

public class DealerMapper {
    public static DealerEntity toEntity(Dealer domain) {
        List<ClientEntity> clients = ClientMapper.toEntities(domain.getClients());
        List<MaterialEntity> materials = MaterialMapper.toEntities(domain.getMaterials());
        return new DealerEntity(domain.getID().getValue(), domain.getAlias().getValue(),
                domain.getRole(), clients, materials);
    }

    public static Dealer toDomain(DealerEntity entity) {
        Dealer dealer = Dealer.of(UserID.fromString(entity.getID().toString()), Alias.fromString(entity.getAlias()));
        dealer.setClients(ClientMapper.toDomains(entity.getClients()));
        dealer.setMaterials(MaterialMapper.toDomains(entity.getMaterials()));
        return dealer;
    }
}
