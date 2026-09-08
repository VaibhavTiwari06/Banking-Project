package com.example.gateway.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/dashboard")
public class DashboardController {

    private final WebClient accountClient =
            WebClient.create("http://localhost:8082");

    private final WebClient transactionClient =
            WebClient.create("http://localhost:8083");

    @GetMapping("/{id}")
    public Mono<Map<String, Object>> getDashboard(
            @PathVariable("id") Long id) {

        // Call Account Service
        Mono<Integer> balanceMono = accountClient.get()
                .uri("/{id}/balance", id)
                .retrieve()
                .bodyToMono(Integer.class)
                .onErrorReturn(0);

        // Call Transaction Service
        Mono<List<String>> transactionMono = transactionClient.get()
                .uri("/{id}", id)
                .retrieve()
                .bodyToFlux(String.class)
                .collectList()
                .onErrorReturn(
                        List.of("Transaction data unavailable")
                );

        // Combine both responses
        return Mono.zip(balanceMono, transactionMono)
                .map(tuple -> Map.of(
                        "accountId", id,
                        "balance", tuple.getT1(),
                        "transactions", tuple.getT2()
                ));
    }
}