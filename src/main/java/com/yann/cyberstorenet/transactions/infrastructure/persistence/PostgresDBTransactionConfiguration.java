package com.yann.cyberstorenet.transactions.infrastructure.persistence;

import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@Configuration
@EnableJpaRepositories(basePackageClasses = SpringDataTransactionRepository.class)
public class PostgresDBTransactionConfiguration {
}
