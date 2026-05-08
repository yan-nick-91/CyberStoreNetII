package com.yann.cyberstorenet.transactions.domain.model.vo;

import java.util.Objects;
import java.util.UUID;

public class MaterialID {
    private final UUID value;

    private MaterialID(UUID value) {
        this.value = value;
    }

    public static MaterialID generate() {
        return new MaterialID(UUID.randomUUID());
    }

    public static MaterialID fromString(String value) {
        return new MaterialID(UUID.fromString(value));
    }

    public UUID getValue() {
        return value;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        MaterialID materialID = (MaterialID) o;
        return Objects.equals(value, materialID.value);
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
