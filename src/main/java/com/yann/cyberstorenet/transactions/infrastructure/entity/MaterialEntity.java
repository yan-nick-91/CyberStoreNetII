package com.yann.cyberstorenet.transactions.infrastructure.entity;

import com.yann.cyberstorenet.transactions.domain.model.enums.MaterialType;
import jakarta.persistence.*;

import java.math.BigDecimal;
import java.util.UUID;

@Entity(name = "transaction.MaterialEntity")
@Table(name = "materials")
public class MaterialEntity {
    @Id
    private UUID ID;
    @Column(nullable = false)
    private String name;
    @Enumerated(value = EnumType.STRING)
    @Column(nullable = false)
    private MaterialType type;
    @Column(nullable = false)
    private BigDecimal price;

    public MaterialEntity() {
    }

    public MaterialEntity(UUID ID, String name, MaterialType type, BigDecimal price) {
        this.ID = ID;
        this.name = name;
        this.type = type;
        this.price = price;
    }

    public UUID getID() {
        return ID;
    }

    public String getName() {
        return name;
    }

    public MaterialType getType() {
        return type;
    }

    public BigDecimal getPrice() {
        return price;
    }
}
