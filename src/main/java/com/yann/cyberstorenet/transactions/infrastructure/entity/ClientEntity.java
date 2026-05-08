package com.yann.cyberstorenet.transactions.infrastructure.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.util.UUID;

@Entity(name = "transaction.ClientEntity")
@Table(name = "clients")
public class ClientEntity {
    @Id
    private UUID ID;
    @Column(nullable = false)
    private String alias;

    public ClientEntity() {
    }

    public ClientEntity(UUID ID, String alias) {
        this.ID = ID;
        this.alias = alias;
    }

    public UUID getID() {
        return ID;
    }

    public String getAlias() {
        return alias;
    }
}
