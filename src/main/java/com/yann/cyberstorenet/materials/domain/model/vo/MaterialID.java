package com.yann.cyberstorenet.materials.domain.model.vo;

import com.yann.cyberstorenet.materials.domain.exceptions.InvalidIDException;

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
        try {
            UUID uuid = UUID.fromString(value);
            return new MaterialID(uuid);
        } catch (IllegalArgumentException e) {
            throw new InvalidIDException("Invalid ID format has been set. This should not happen. Contact the admin");
        }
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
