package com.yann.cyberstorenet.transactions.infrastructure.rpc;

import com.yann.cyberstorenet.transactions.domain.service.dto.out.ClientResponseDTO;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;

@Component
public class ClientHttpClient {
    private final WebClient webClient;

    public ClientHttpClient(WebClient webClient) {
        this.webClient = webClient;
    }

    public ClientResponseDTO getClient(String id) {
        return webClient.get()
                        .uri("http://localhost:8020/api/clients/{id}", id)
                        .retrieve()
                        .bodyToMono(ClientResponseDTO.class)
                        .block();
    }
}
