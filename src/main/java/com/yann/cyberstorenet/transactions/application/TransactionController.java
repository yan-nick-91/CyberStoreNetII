package com.yann.cyberstorenet.transactions.application;

import com.yann.cyberstorenet.transactions.domain.service.TransactionService;
import com.yann.cyberstorenet.transactions.domain.service.dto.in.TransactionRequestDTO;
import com.yann.cyberstorenet.users.domain.service.dto.UserResponseDTO;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/transactions")
public class TransactionController {
    private final TransactionService transactionService;

    public TransactionController(TransactionService transactionService) {
        this.transactionService = transactionService;
    }

    @PostMapping
    public ResponseEntity<String> createTransaction(@RequestBody TransactionRequestDTO dto) {
        return new ResponseEntity<>(transactionService.createTransaction(dto), HttpStatus.CREATED);
    }
}
