package com.yann.cyberstorenet.users.domain.service;

import com.yann.cyberstorenet.users.domain.service.dto.DealerResponseDTO;
import com.yann.cyberstorenet.users.domain.service.dto.DealerToTransactionDTO;
import com.yann.cyberstorenet.users.domain.service.dto.UserResponseDTO;
import com.yann.cyberstorenet.users.domain.service.dto.in.UserRequestDTO;

import java.util.List;

public interface DealerService {
    DealerToTransactionDTO getDealerByIDForTransaction(String id);
    String createDealer(UserRequestDTO dto);
    UserResponseDTO findDealer(String id);
    List<UserResponseDTO> findAllDealers();
}
