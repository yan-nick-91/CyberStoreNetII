package com.yann.cyberstorenet.transactions.domain.service;

import com.yann.cyberstorenet.transactions.domain.exceptions.NotFoundException;
import com.yann.cyberstorenet.transactions.domain.service.dto.out.ClientResponseDTO;
import com.yann.cyberstorenet.transactions.domain.service.dto.out.MaterialResponseDTO;
import com.yann.cyberstorenet.transactions.domain.model.Client;
import com.yann.cyberstorenet.transactions.domain.model.Dealer;
import com.yann.cyberstorenet.transactions.domain.model.Material;
import com.yann.cyberstorenet.transactions.domain.model.Transaction;
import com.yann.cyberstorenet.transactions.domain.model.enums.MaterialType;
import com.yann.cyberstorenet.transactions.domain.model.vo.*;
import com.yann.cyberstorenet.transactions.domain.model.vo.TransactionLine;
import com.yann.cyberstorenet.transactions.domain.repository.TransactionRepository;
import com.yann.cyberstorenet.transactions.domain.service.dto.in.TransactionRequestDTO;
import com.yann.cyberstorenet.transactions.domain.service.dto.out.TransactionResponseDTO;
import com.yann.cyberstorenet.transactions.domain.service.mapper.TransactionMapper;
import com.yann.cyberstorenet.transactions.infrastructure.rpc.ClientHttpClient;
import com.yann.cyberstorenet.transactions.infrastructure.rpc.DealerHttpClient;
import com.yann.cyberstorenet.transactions.infrastructure.rpc.MaterialHttpClient;
import com.yann.cyberstorenet.transactions.domain.service.dto.out.DealerResponseDTO;

import java.util.List;

public class DomainTransactionService implements TransactionService {
    private final TransactionRepository transactionRepository;
    private final ClientHttpClient clientHttpClient;
    private final DealerHttpClient dealerHttpClient;
    private final MaterialHttpClient materialHttpClient;

    public DomainTransactionService(TransactionRepository transactionRepository,
                                    ClientHttpClient clientHttpClient,
                                    DealerHttpClient dealerHttpClient,
                                    MaterialHttpClient materialHttpClient) {
        this.transactionRepository = transactionRepository;
        this.clientHttpClient = clientHttpClient;
        this.dealerHttpClient = dealerHttpClient;
        this.materialHttpClient = materialHttpClient;
    }

    @Override
    public String createTransaction(TransactionRequestDTO dto) {
        ClientResponseDTO client = clientHttpClient.getClient(dto.clientID());
        DealerResponseDTO dealer = dealerHttpClient.getDealer(dto.dealerID());

        List<TransactionLine> lines =
                dto.transactionLine()
                   .stream()
                   .map(line -> {
                       MaterialResponseDTO material = materialHttpClient.getMaterial(line.materialID());
                       return TransactionLine.createNewLine(Material.of(
                               MaterialID.fromString(material.ID()),
                               MaterialName.fromString(material.name()),
                               MaterialType.valueOf(material.type()),
                               MaterialPrice.of(material.price())
                       ), line.quantity());
                   }).toList();

        TransactionID ID = TransactionID.generate();
        Client c = Client.of(UserID.fromString(client.ID()), Alias.fromString(client.alias()));
        Dealer d = Dealer.of(UserID.fromString(dealer.ID()), Alias.fromString(dealer.alias()));
        Transaction transaction = Transaction.of(ID, c, d, lines);

        transactionRepository.save(transaction);
        return ID.toString();
    }

    @Override
    public TransactionResponseDTO findTransaction(String id) {
        Transaction transaction = transactionRepository.findById(TransactionID.fromString(id))
                                                       .orElseThrow(() ->
                                                               new NotFoundException("Transaction not found"));
        return TransactionMapper.toResponseDTO(transaction);
    }

    @Override
    public List<TransactionResponseDTO> findListOfTransactions() {
        List<Transaction> transactions = transactionRepository.findAll();
        return transactions.stream()
                           .map(TransactionMapper::toResponseDTO)
                           .toList();
    }
}
