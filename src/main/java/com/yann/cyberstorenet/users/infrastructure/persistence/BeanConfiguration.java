package com.yann.cyberstorenet.users.infrastructure.persistence;

import com.yann.cyberstorenet.users.domain.repository.ClientRepository;
import com.yann.cyberstorenet.users.domain.repository.DealerRepository;
import com.yann.cyberstorenet.users.domain.service.ClientService;
import com.yann.cyberstorenet.users.domain.service.DealerService;
import com.yann.cyberstorenet.users.domain.service.DomainClientService;
import com.yann.cyberstorenet.users.domain.service.DomainDealerService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration("userBeanConfiguration")
public class BeanConfiguration {
    @Bean
    public ClientService clientService(ClientRepository repository) {
        return new DomainClientService(repository);
    }

    @Bean
    public DealerService dealerService(DealerRepository repository) {
        return new DomainDealerService(repository);
    }
}
