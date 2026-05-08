package com.yann.cyberstorenet.materials.infrastructure.persistence;

import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@Configuration
@EnableJpaRepositories(basePackageClasses = SpringDataMaterialRepository.class)
public class PostgresDBMaterialConfiguration {
}
