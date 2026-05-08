package com.yann.cyberstorenet.users.domain.service;

import com.yann.cyberstorenet.users.domain.model.Client;
import com.yann.cyberstorenet.users.domain.model.vo.Alias;
import com.yann.cyberstorenet.users.domain.model.vo.UserID;
import com.yann.cyberstorenet.users.domain.repository.ClientRepository;
import com.yann.cyberstorenet.users.domain.service.dto.UserResponseDTO;
import com.yann.cyberstorenet.users.domain.service.dto.ClientToTransactionDTO;
import com.yann.cyberstorenet.users.domain.service.dto.in.UserRequestDTO;

import java.util.List;

public class DomainClientService implements ClientService {
    private final ClientRepository clientRepository;

    public DomainClientService(ClientRepository clientRepository) {
        this.clientRepository = clientRepository;
    }

    @Override
    public ClientToTransactionDTO getClientByIDForTransaction(String id) {
        return null;
    }

    @Override
    public String createClient(UserRequestDTO dto) {
        Alias alias = Alias.create(dto.alias());
        Client client = Client.registerClient(alias);
        clientRepository.save(client);
        return client.getID().toString();
    }

    @Override
    public UserResponseDTO findClient(String id) {
        return clientRepository.findById(UserID.fromString(id))
                               .map(client -> new UserResponseDTO(
                                       client.getID().toString(),
                                       client.getAlias().getValue(),
                                       client.getRole().name()))
                               .orElseThrow(() -> new RuntimeException("User not found"));

    }

    @Override
    public List<UserResponseDTO> findAllClients() {
        return clientRepository.findAll()
                               .stream()
                               .map(client -> new UserResponseDTO(
                                       client.getID().toString(),
                                       client.getAlias().getValue(),
                                       client.getRole().name()))
                               .toList();
    }
}
