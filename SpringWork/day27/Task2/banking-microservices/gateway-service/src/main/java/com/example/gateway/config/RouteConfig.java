package com.example.gateway.config;

import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Gateway routing is now fully defined in application.yml (spring.cloud.gateway.routes).
 *
 * This RouteConfig bean only adds the /dashboard/** route which is handled
 * internally by DashboardController inside the gateway itself — it cannot be
 * defined in YAML because there is no downstream URI to forward to.
 *
 * Routes defined in application.yml:
 *   /users/**        → user-service        :8081  (no stripPrefix)
 *   /account/**      → account-service     :8082  (StripPrefix=1 + RateLimiter)
 *   /transaction/**  → transaction-service :8083  (StripPrefix=1 + CB + RateLimiter)
 *
 * Route defined here (Java DSL):
 *   /dashboard/**    → DashboardController (internal, no forwarding)
 */
@Configuration
public class RouteConfig {

    @Bean
    public RouteLocator dashboardRoute(RouteLocatorBuilder builder) {
        return builder.routes()
                // /dashboard/{id} is handled by DashboardController inside this
                // gateway process. We route it to localhost:8085 (self) so the
                // gateway forwards it internally and DashboardController picks it up.
                .route("dashboard_route", r -> r
                        .path("/dashboard/**")
                        .uri("http://localhost:8085"))
                .build();
    }
}
