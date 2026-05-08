package com.yann.cyberstorenet.users.infrastructure.persistence;

import com.yann.cyberstorenet.users.infrastructure.entity.ClientEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface SpringDataClientRepository extends JpaRepository<ClientEntity, UUID> {
}
