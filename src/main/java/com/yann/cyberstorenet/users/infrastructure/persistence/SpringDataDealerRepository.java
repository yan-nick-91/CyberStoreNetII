package com.yann.cyberstorenet.users.infrastructure.persistence;

import com.yann.cyberstorenet.users.infrastructure.entity.DealerEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface SpringDataDealerRepository extends JpaRepository<DealerEntity, UUID> {
}
