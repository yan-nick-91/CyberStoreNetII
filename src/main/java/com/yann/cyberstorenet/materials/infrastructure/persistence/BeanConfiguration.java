package com.yann.cyberstorenet.materials.infrastructure.persistence;

import com.yann.cyberstorenet.materials.domain.repository.MaterialRepository;
import com.yann.cyberstorenet.materials.domain.service.DomainMaterialService;
import com.yann.cyberstorenet.materials.domain.service.MaterialService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration("materialBeanConfiguration")
public class BeanConfiguration {
    @Bean
    MaterialService materialService(MaterialRepository materialRepository) {
        return new DomainMaterialService(materialRepository);
    }
}
