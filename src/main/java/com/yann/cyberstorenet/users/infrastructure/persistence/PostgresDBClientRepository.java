package com.yann.cyberstorenet.users.infrastructure.persistence;

import com.yann.cyberstorenet.users.domain.model.Client;
import com.yann.cyberstorenet.users.domain.model.vo.UserID;
import com.yann.cyberstorenet.users.domain.repository.ClientRepository;
import com.yann.cyberstorenet.users.infrastructure.mappers.ClientMapper;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
public class PostgresDBClientRepository implements ClientRepository {
    private final SpringDataClientRepository repository;

    public PostgresDBClientRepository(SpringDataClientRepository repository) {
        this.repository = repository;
    }

    @Override
    public void save(Client client) {
        repository.save(ClientMapper.toEntity(client));
    }

    @Override
    public Optional<Client> findById(UserID id) {
        return repository.findById(id.getValue()).map(ClientMapper::toDomain);
    }

    @Override
    public List<Client> findAll() {
        return repository.findAll().stream().map(ClientMapper::toDomain).toList();
    }
}
