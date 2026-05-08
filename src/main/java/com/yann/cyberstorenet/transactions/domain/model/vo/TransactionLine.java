package com.yann.cyberstorenet.transactions.domain.model.vo;

import com.yann.cyberstorenet.transactions.domain.model.Material;

import java.math.BigDecimal;
import java.util.Objects;

public class TransactionLine {
    private final Material material;
    private final int quantity;

    private TransactionLine(Material material, int quantity) {
        this.material = material;
        this.quantity = quantity;
    }

    public static TransactionLine createNewLine(Material material, int quantity) {
        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity must be greater than zero");
        }
        return new TransactionLine(material, quantity);
    }

    public static TransactionLine of(Material material, int quantity) {
        return new TransactionLine(material, quantity);
    }

    public Material getMaterial() {
        return material;
    }

    public int getQuantity() {
        return quantity;
    }

    public Price getSubTotal() {
        return Price.create(
                material.getPrice()
                        .getValue()
                        .multiply(BigDecimal.valueOf(quantity))
        );
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        TransactionLine that = (TransactionLine) o;
        return quantity == that.quantity && Objects.equals(material, that.material);
    }

    @Override
    public int hashCode() {
        return Objects.hash(material, quantity);
    }
}
