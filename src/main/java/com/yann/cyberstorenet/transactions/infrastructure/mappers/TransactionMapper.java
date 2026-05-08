package com.yann.cyberstorenet.transactions.infrastructure.mappers;

import com.yann.cyberstorenet.transactions.domain.model.Client;
import com.yann.cyberstorenet.transactions.domain.model.Dealer;
import com.yann.cyberstorenet.transactions.domain.model.Transaction;
import com.yann.cyberstorenet.transactions.domain.model.vo.Alias;
import com.yann.cyberstorenet.transactions.domain.model.vo.TransactionID;
import com.yann.cyberstorenet.transactions.domain.model.vo.TransactionLine;
import com.yann.cyberstorenet.transactions.domain.model.vo.UserID;
import com.yann.cyberstorenet.transactions.infrastructure.entity.TransactionEntity;
import com.yann.cyberstorenet.transactions.infrastructure.entity.TransactionLineEntity;

import java.util.List;

public class TransactionMapper {
    public static TransactionEntity toEntity(Transaction domain) {
        TransactionEntity entity = new TransactionEntity(domain.getID().getValue(),
                ClientMapper.toEntity(domain.getClient()),
                DealerMapper.toEntity(domain.getDealer()),
                null,
                domain.getTotalPrice().getValue());

        List<TransactionLineEntity> lines = TransactionLineMapper.toEntitiesCreate(domain.getLines());
        entity.setTransactionLines(lines);
        return entity;
    }

    public static Transaction toDomain(TransactionEntity entity) {
        Client client = Client.of(UserID.fromString(entity.getClientEntity().getID().toString()),
                Alias.fromString(entity.getClientEntity().getAlias()));

        Dealer dealer = Dealer.of(UserID.fromString(entity.getDealerEntity().getID().toString()),
                Alias.fromString(entity.getDealerEntity().getAlias()));

        List<TransactionLine> lines = TransactionLineMapper.toDomains(entity.getTransactionLines());

        return Transaction.of(TransactionID.fromString(entity.getID().toString()), client, dealer, lines);
    }

}
