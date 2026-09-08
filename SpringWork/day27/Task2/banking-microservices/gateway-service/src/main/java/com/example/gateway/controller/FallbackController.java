package com.example.gateway.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Fallback controller invoked by the circuit breaker when the downstream
 * service is unavailable.
 */
@RestController
public class FallbackController {

    @GetMapping("/fallback/transaction")
    public String transactionFallback() {
        return "Transaction service is currently unavailable. Please try later.";
    }
}
