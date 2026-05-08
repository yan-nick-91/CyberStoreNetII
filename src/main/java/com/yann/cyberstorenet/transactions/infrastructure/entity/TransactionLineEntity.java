package com.yann.cyberstorenet.transactions.infrastructure.entity;

import jakarta.persistence.*;

import java.util.UUID;

@Entity(name = "transaction.TransactionLineEntity")
@Table(name = "transaction_lines")
public class TransactionLineEntity {
    @Id
    private UUID ID;
    @OneToOne
    @JoinColumn(name = "material_id")
    private MaterialEntity material;
    @Column(nullable = false)
    private int quantity;

    @ManyToOne
    @JoinColumn(name = "transaction_id", nullable = false)
    private TransactionEntity transaction;

    public TransactionLineEntity() {
    }

    public TransactionLineEntity(UUID ID, MaterialEntity material, int quantity) {
        this.ID = ID;
        this.material = material;
        this.quantity = quantity;
    }

    public void setTransaction(TransactionEntity transaction) {
        this.transaction = transaction;
    }

    public UUID getID() {
        return ID;
    }

    public MaterialEntity getMaterial() {
        return material;
    }

    public int getQuantity() {
        return quantity;
    }
}
