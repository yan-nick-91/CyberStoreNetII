package com.yann.cyberstorenet.materials.domain.model.vo;

import com.yann.cyberstorenet.materials.domain.exceptions.BelowMinimumException;

import java.math.BigDecimal;
import java.util.Objects;

public class MaterialPrice {
    private final BigDecimal value;

    private MaterialPrice(BigDecimal value) {
        this.value = value;
    }

    public static MaterialPrice create(BigDecimal value) {
        if (value == null || value.compareTo(BigDecimal.ZERO) <= 0.0) {
            throw new BelowMinimumException("Price of material must be greater than 0.0");
        }
        return new MaterialPrice(value);
    }

    public static MaterialPrice of(BigDecimal value) {
        return new MaterialPrice(value);
    }

    public BigDecimal getValue() {
        return value;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        MaterialPrice price = (MaterialPrice) o;
        return Objects.equals(value, price.value);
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
