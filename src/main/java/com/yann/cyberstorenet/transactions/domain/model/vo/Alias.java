package com.yann.cyberstorenet.transactions.domain.model.vo;

import java.util.Objects;

public class Alias {
    private final String value;

    private Alias(String value) {
        this.value = value;
    }

    public static Alias create(String value) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException("Alias cannot be empty");
        }
        return new Alias(value);
    }

    public static Alias fromString(String value) {
        return new Alias(value);
    }

    public String getValue() {
        return value;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Alias alias = (Alias) o;
        return Objects.equals(value, alias.value);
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
