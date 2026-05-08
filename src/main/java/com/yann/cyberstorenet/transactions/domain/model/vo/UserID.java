package com.yann.cyberstorenet.transactions.domain.model.vo;

import java.util.Objects;
import java.util.UUID;

public class UserID {
    private final UUID value;

    private UserID(UUID value) {
        this.value = value;
    }

    public static UserID generate() {
        return new UserID(UUID.randomUUID());
    }

    public static UserID fromString(String value) {
        return new UserID(UUID.fromString(value));
    }

    public UUID getValue() {
        return value;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        UserID userID = (UserID) o;
        return Objects.equals(value, userID.value);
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
