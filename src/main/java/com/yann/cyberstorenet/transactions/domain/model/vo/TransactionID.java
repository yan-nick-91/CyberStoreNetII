package com.yann.cyberstorenet.transactions.domain.model.vo;

import java.util.Objects;
import java.util.UUID;

public class TransactionID {
    private final UUID value;

    private TransactionID(UUID value) {
        this.value = value;
    }

    public static TransactionID generate() {
        return new TransactionID(UUID.randomUUID());
    }

    public static TransactionID fromString(String value) {
        return new TransactionID(UUID.fromString(value));
    }

    public UUID getValue() {
        return value;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        TransactionID transactionID = (TransactionID) o;
        return Objects.equals(value, transactionID.value);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(value);
    }

    @Override
    public String toString() {
        return value.toString();
    }
}
