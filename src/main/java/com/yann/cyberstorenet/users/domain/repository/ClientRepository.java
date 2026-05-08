package com.yann.cyberstorenet.users.domain.repository;

import com.yann.cyberstorenet.users.domain.model.Client;
import com.yann.cyberstorenet.users.domain.model.vo.UserID;

import java.util.List;
import java.util.Optional;

public interface ClientRepository {
    void save(Client client);

    Optional<Client> findById(UserID id);

    List<Client> findAll();
}
