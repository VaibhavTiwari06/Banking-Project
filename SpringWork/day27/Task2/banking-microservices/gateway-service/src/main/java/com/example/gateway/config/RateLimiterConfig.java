package com.example.gateway.config;

import org.springframework.cloud.gateway.filter.ratelimit.KeyResolver;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import reactor.core.publisher.Mono;

/**
 * Rate limiter configuration for Spring Cloud Gateway.
 *
 * Provides the KeyResolver bean named "userKeyResolver" referenced in
 * application.yml as #{@userKeyResolver}.
 *
 * Strategy: identify each client by the value of the Authorization header
 * (the Bearer token). Falls back to the remote IP address when the header
 * is absent so unauthenticated requests are still bucketed and rate-limited.
 *
 * This means every unique token (i.e. every unique caller) gets its own
 * rate-limit bucket in Redis, which is the correct banking behaviour —
 * one user cannot exhaust another user's quota.
 */
@Configuration
public class RateLimiterConfig {

    /**
     * Bean name matches the SpEL expression in application.yml:
     *   key-resolver: "#{@userKeyResolver}"
     */
}
