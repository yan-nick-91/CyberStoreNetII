package com.yann.cyberstorenet.users.application.middleware;

import com.yann.cyberstorenet.users.domain.exceptions.InvalidRoleException;
import com.yann.cyberstorenet.users.domain.exceptions.NotFoundException;
import com.yann.cyberstorenet.users.domain.model.enums.Role;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice(name = "user.GlobalExceptionHandler")
public class GlobalExceptionHandler {

    // Status 4xx
    @ExceptionHandler(InvalidRoleException.class)
    public ResponseEntity<String> handleInvalidRoleException(InvalidRoleException e) {
        return new ResponseEntity<>(e.getMessage(), HttpStatus.UNAUTHORIZED);
    }

    @ExceptionHandler(NotFoundException.class)
    public ResponseEntity<String> handleNotFoundException(NotFoundException e) {
        return new ResponseEntity<>(e.getMessage(), HttpStatus.NOT_FOUND);
    }
}
