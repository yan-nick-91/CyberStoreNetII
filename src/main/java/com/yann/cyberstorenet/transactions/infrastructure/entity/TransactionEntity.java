package com.yann.cyberstorenet.transactions.infrastructure.entity;

import jakarta.persistence.*;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

@Entity(name = "transaction.TransactionEntity")
@Table(name = "transactions")
public class TransactionEntity {
    @Id
    private UUID ID;
    @OneToOne
    @JoinColumn(name = "client_id", referencedColumnName = "ID")
    private ClientEntity clientEntity;
    @OneToOne
    @JoinColumn(name = "dealer_id", referencedColumnName = "ID")
    private DealerEntity dealerEntity;
    @OneToMany(mappedBy = "transaction")
    private List<TransactionLineEntity> transactionLines;
    @Column(nullable = false)
    private BigDecimal totalPrice;

    public TransactionEntity() {
    }

    public TransactionEntity(UUID ID, ClientEntity clientEntity, DealerEntity dealerEntity,
                             List<TransactionLineEntity> transactionLines, BigDecimal totalPrice) {
        this.ID = ID;
        this.clientEntity = clientEntity;
        this.dealerEntity = dealerEntity;
        this.transactionLines = transactionLines;
        this.totalPrice = totalPrice;
    }

    public void setTransactionLines(List<TransactionLineEntity> lines) {
        this.transactionLines = lines;

        if (lines != null) {
            for (TransactionLineEntity line : lines) {
                line.setTransaction(this);
            }
        }
    }

    public UUID getID() {
        return ID;
    }

    public ClientEntity getClientEntity() {
        return clientEntity;
    }

    public DealerEntity getDealerEntity() {
        return dealerEntity;
    }

    public List<TransactionLineEntity> getTransactionLines() {
        return transactionLines;
    }

    public BigDecimal getTotalPrice() {
        return totalPrice;
    }
}
