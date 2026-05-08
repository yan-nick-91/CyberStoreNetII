package com.yann.cyberstorenet.materials.domain.exceptions;

public class InvalidIDException extends RuntimeException {
    public InvalidIDException(String message) {
        super(message);
    }
}
