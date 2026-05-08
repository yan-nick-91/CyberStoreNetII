package com.yann.cyberstorenet.transactions.infrastructure.rpc;

import com.yann.cyberstorenet.transactions.domain.service.dto.out.MaterialResponseDTO;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;

@Component
public class MaterialHttpClient {
    private final WebClient webClient;

    public MaterialHttpClient(WebClient webClient) {
        this.webClient = webClient;
    }

    public MaterialResponseDTO getMaterial(String id) {
        return webClient.get()
                        .uri("http://localhost:8020/api/materials/{id}", id)
                        .retrieve()
                        .bodyToMono(MaterialResponseDTO.class)
                        .block();
    }
}
