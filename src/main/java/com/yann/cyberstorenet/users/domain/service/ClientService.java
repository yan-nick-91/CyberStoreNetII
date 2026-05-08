package com.yann.cyberstorenet.users.domain.service;

import com.yann.cyberstorenet.users.domain.service.dto.UserResponseDTO;
import com.yann.cyberstorenet.users.domain.service.dto.ClientToTransactionDTO;
import com.yann.cyberstorenet.users.domain.service.dto.in.UserRequestDTO;

import java.util.List;

public interface ClientService {
    ClientToTransactionDTO getClientByIDForTransaction(String id);
    String createClient(UserRequestDTO dto);
    UserResponseDTO findClient(String id);
    List<UserResponseDTO> findAllClients();
}
