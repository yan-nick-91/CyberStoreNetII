package com.yann.cyberstorenet.materials.domain.model.vo;

import com.yann.cyberstorenet.materials.domain.exceptions.InvalidMaterialPropException;

import java.util.Objects;

public class MaterialName {
    private final String value;

    private MaterialName(String value) {
        this.value = value;
    }

    public static MaterialName create(String value) {
        if (value == null || value.isBlank()) {
            throw new InvalidMaterialPropException("Name of material cannot be empty");
        }
        return new MaterialName(value);
    }

    public static MaterialName fromString(String value) {
        return new MaterialName(value);
    }

    public String getValue() {
        return value;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        MaterialName that = (MaterialName) o;
        return Objects.equals(value, that.value);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(value);
    }

    @Override
    public String toString() {
        return value;
    }
}
