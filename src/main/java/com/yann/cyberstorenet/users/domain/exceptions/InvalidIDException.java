package com.yann.cyberstorenet.users.domain.exceptions;

public class InvalidIDException extends RuntimeException {
    public InvalidIDException(String message) {
        super(message);
    }
}
