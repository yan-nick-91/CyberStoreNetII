package com.yann.cyberstorenet.users.application;

import com.yann.cyberstorenet.users.domain.service.DealerService;
import com.yann.cyberstorenet.users.domain.service.dto.DealerResponseDTO;
import com.yann.cyberstorenet.users.domain.service.dto.UserResponseDTO;
import com.yann.cyberstorenet.users.domain.service.dto.in.UserRequestDTO;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/dealers")
public class DealerController {
    private final DealerService dealerService;

    public DealerController(DealerService dealerService) {
        this.dealerService = dealerService;
    }

    @PostMapping
    public ResponseEntity<String> createDealer(@RequestBody UserRequestDTO dto) {
        return new ResponseEntity<>(dealerService.createDealer(dto), HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<UserResponseDTO> findDealer(@PathVariable String id) {
        return new ResponseEntity<>(dealerService.findDealer(id), HttpStatus.OK);
    }

    @GetMapping
    public ResponseEntity<List<UserResponseDTO>> findAllDealers() {
        return new ResponseEntity<>(dealerService.findAllDealers(), HttpStatus.OK);
    }
}
