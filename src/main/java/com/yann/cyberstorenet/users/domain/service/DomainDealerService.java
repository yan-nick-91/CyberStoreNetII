package com.yann.cyberstorenet.users.domain.service;

import com.yann.cyberstorenet.users.domain.model.Dealer;
import com.yann.cyberstorenet.users.domain.model.vo.Alias;
import com.yann.cyberstorenet.users.domain.model.vo.UserID;
import com.yann.cyberstorenet.users.domain.repository.DealerRepository;
import com.yann.cyberstorenet.users.domain.service.dto.DealerResponseDTO;
import com.yann.cyberstorenet.users.domain.service.dto.DealerToTransactionDTO;
import com.yann.cyberstorenet.users.domain.service.dto.UserResponseDTO;
import com.yann.cyberstorenet.users.domain.service.dto.in.UserRequestDTO;

import java.util.List;

public class DomainDealerService implements DealerService {
    private final DealerRepository dealerRepository;

    public DomainDealerService(DealerRepository dealerRepository) {
        this.dealerRepository = dealerRepository;
    }

    @Override
    public DealerToTransactionDTO getDealerByIDForTransaction(String id) {
        return null;
    }

    @Override
    public String createDealer(UserRequestDTO dto) {
        Alias alias = Alias.create(dto.alias());
        Dealer dealer = Dealer.registerDealer(alias);
        dealerRepository.save(dealer);
        return dealer.getID().toString();
    }

    @Override
    public UserResponseDTO findDealer(String id) {
        return dealerRepository.findById(UserID.fromString(id))
                               .map(dealer -> new UserResponseDTO(
                                       dealer.getID().toString(),
                                       dealer.getAlias().getValue(),
                                       dealer.getRole().name()))
                               .orElseThrow(() -> new RuntimeException("Dealer not found"));
    }

    @Override
    public List<UserResponseDTO> findAllDealers() {
        return dealerRepository.findAll()
                               .stream()
                               .map(dealer -> new UserResponseDTO(
                                       dealer.getID().toString(),
                                       dealer.getAlias().getValue(),
                                       dealer.getRole().name()))
                               .toList();
    }
}
