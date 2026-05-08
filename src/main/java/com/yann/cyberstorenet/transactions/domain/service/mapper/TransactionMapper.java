package com.yann.cyberstorenet.transactions.domain.service.mapper;

import com.yann.cyberstorenet.transactions.domain.model.Transaction;
import com.yann.cyberstorenet.transactions.domain.service.dto.out.ClientResponseDTO;
import com.yann.cyberstorenet.transactions.domain.service.dto.out.DealerResponseDTO;
import com.yann.cyberstorenet.transactions.domain.service.dto.out.MaterialResponseDTO;
import com.yann.cyberstorenet.transactions.domain.service.dto.out.TransactionResponseDTO;

public class TransactionMapper {
    public static TransactionResponseDTO toResponseDTO(Transaction transaction) {
        return new TransactionResponseDTO(transaction.getID().toString(),
                new ClientResponseDTO(
                        transaction.getClient().getID().toString(),
                        transaction.getClient().getAlias().getValue()),
                new DealerResponseDTO(
                        transaction.getDealer().getID().toString(),
                        transaction.getDealer().getAlias().getValue()),
                transaction.getLines()
                           .stream()
                           .map(line -> new MaterialResponseDTO(
                                   line.getMaterial().getID().toString(),
                                   line.getMaterial().getName().getValue(),
                                   line.getMaterial().getType().name(),
                                   line.getQuantity(),
                                   line.getMaterial().getPrice().getValue()
                           )).toList(),
                transaction.getTotalPrice().getValue());
    }
}
