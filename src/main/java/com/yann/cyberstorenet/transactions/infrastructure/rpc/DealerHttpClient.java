package com.yann.cyberstorenet.transactions.infrastructure.rpc;

import com.yann.cyberstorenet.transactions.domain.service.dto.out.DealerResponseDTO;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;

@Component
public class DealerHttpClient {
    private final WebClient webClient;

    public DealerHttpClient(WebClient webClient) {
        this.webClient = webClient;
    }

    public DealerResponseDTO getDealer(String id) {
        return webClient.get()
                        .uri("http://localhost:8020/api/dealers/{id}", id)
                        .retrieve()
                        .bodyToMono(DealerResponseDTO.class)
                        .block();
    }
}
