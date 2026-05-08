package com.yann.cyberstorenet.transactions.infrastructure.persistence;

import com.yann.cyberstorenet.transactions.domain.repository.TransactionRepository;
import com.yann.cyberstorenet.transactions.domain.service.DomainTransactionService;
import com.yann.cyberstorenet.transactions.domain.service.TransactionService;
import com.yann.cyberstorenet.transactions.infrastructure.rpc.ClientHttpClient;
import com.yann.cyberstorenet.transactions.infrastructure.rpc.DealerHttpClient;
import com.yann.cyberstorenet.transactions.infrastructure.rpc.MaterialHttpClient;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration("transactionBeanConfiguration")
public class BeanConfiguration {
    @Bean
    TransactionService transactionService(TransactionRepository transactionRepository,
                                          ClientHttpClient clientHttpClient,
                                          DealerHttpClient dealerHttpClient,
                                          MaterialHttpClient materialHttpClient) {
        return new DomainTransactionService(transactionRepository, clientHttpClient,
                dealerHttpClient, materialHttpClient);
    }
}
