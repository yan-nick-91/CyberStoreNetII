package com.yann.cyberstorenet.users.infrastructure.persistence;

import com.yann.cyberstorenet.users.domain.model.Dealer;
import com.yann.cyberstorenet.users.domain.model.vo.UserID;
import com.yann.cyberstorenet.users.domain.repository.DealerRepository;
import com.yann.cyberstorenet.users.infrastructure.mappers.DealerMapper;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
public class PostgresDBDealerRepository implements DealerRepository {
    private final SpringDataDealerRepository repository;

    public PostgresDBDealerRepository(SpringDataDealerRepository repository) {
        this.repository = repository;
    }

    @Override
    public void save(Dealer dealer) {
        repository.save(DealerMapper.toEntity(dealer));
    }

    @Override
    public Optional<Dealer> findById(UserID id) {
        return repository.findById(id.getValue()).map(DealerMapper::toDomain);
    }

    @Override
    public List<Dealer> findAll() {
        return repository.findAll().stream().map(DealerMapper::toDomain).toList();
    }
}
