package com.yann.cyberstorenet.transactions.domain.model.vo;

import java.math.BigDecimal;
import java.util.Objects;

public class Price {
    private final BigDecimal value;

    private Price(BigDecimal value) {
        this.value = value;
    }

    public static Price create(BigDecimal value) {
        if (value == null || value.compareTo(BigDecimal.ZERO) <= 0.0) {
            throw new IllegalArgumentException("Value cannot");
        }
        return new Price(value);
    }

    public static Price of(BigDecimal value) {
        return new Price(value);
    }

    public BigDecimal getValue() {
        return value;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Price price = (Price) o;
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
