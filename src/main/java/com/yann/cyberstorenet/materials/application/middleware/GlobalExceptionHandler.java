package com.yann.cyberstorenet.materials.application.middleware;

import com.yann.cyberstorenet.materials.domain.exceptions.BelowMinimumException;
import com.yann.cyberstorenet.materials.domain.exceptions.InvalidIDException;
import com.yann.cyberstorenet.materials.domain.exceptions.InvalidMaterialPropException;
import com.yann.cyberstorenet.materials.domain.exceptions.NotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice(name = "material.GlobalExceptionHandler")
public class GlobalExceptionHandler {

    // 4xx status
    @ExceptionHandler(BelowMinimumException.class)
    public ResponseEntity<String> handleBelowMinimumException(BelowMinimumException e) {
        return new ResponseEntity<>(e.getMessage(), HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(InvalidMaterialPropException.class)
    public ResponseEntity<String> handleInvalidMaterialPropException(InvalidIDException e) {
        return new ResponseEntity<>(e.getMessage(), HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(NotFoundException.class)
    public ResponseEntity<String> handleNotFoundException(NotFoundException e) {
        return new ResponseEntity<>(e.getMessage(), HttpStatus.NOT_FOUND);
    }

    // 5xx status
    @ExceptionHandler(InvalidIDException.class)
    public ResponseEntity<String> handleInvalidIDException(InvalidIDException e) {
        return new ResponseEntity<>(e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
    }
}
