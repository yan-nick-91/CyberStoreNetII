package com.yann.cyberstorenet.users.infrastructure.persistence;

import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@Configuration
@EnableJpaRepositories(basePackages = "com.yann.cyberstorenet.users.infrastructure")
public class PostgresDBUserConfiguration {
}
