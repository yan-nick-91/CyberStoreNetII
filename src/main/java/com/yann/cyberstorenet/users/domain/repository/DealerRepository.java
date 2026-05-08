package com.yann.cyberstorenet.users.domain.repository;

import com.yann.cyberstorenet.users.domain.model.vo.UserID;
import com.yann.cyberstorenet.users.domain.model.Dealer;

import java.util.List;
import java.util.Optional;

public interface DealerRepository {
    void save(Dealer dealer);

    Optional<Dealer> findById(UserID id);

    List<Dealer> findAll();
}
