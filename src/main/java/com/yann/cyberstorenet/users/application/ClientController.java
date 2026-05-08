package com.yann.cyberstorenet.users.application;

import com.yann.cyberstorenet.users.domain.service.ClientService;
import com.yann.cyberstorenet.users.domain.service.dto.UserResponseDTO;
import com.yann.cyberstorenet.users.domain.service.dto.in.UserRequestDTO;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/clients")
public class ClientController {
    private final ClientService clientService;

    public ClientController(ClientService clientService) {
        this.clientService = clientService;
    }

    @PostMapping
    public ResponseEntity<String> createClient(@RequestBody UserRequestDTO dto) {
        return new ResponseEntity<>(clientService.createClient(dto), HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<UserResponseDTO> findClient(@PathVariable String id) {
        return new ResponseEntity<>(clientService.findClient(id), HttpStatus.OK);
    }
}
