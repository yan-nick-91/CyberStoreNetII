package com.yann.cyberstorenet.materials.domain.exceptions;

public class BelowMinimumException extends RuntimeException {
    public BelowMinimumException(String message) {
        super(message);
    }
}
