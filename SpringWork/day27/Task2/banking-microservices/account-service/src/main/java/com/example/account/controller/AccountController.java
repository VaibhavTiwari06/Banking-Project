package com.example.account.controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestTemplate;

import java.util.Map;

/**
 * Delegates balance queries to user-service (:8081).
 *
 * Endpoint: GET /{id}/balance
 *
 * There is NO @RequestMapping("/account") here intentionally.
 * The gateway applies stripPrefix(1) to remove the "/account" segment before
 * forwarding, so this service receives the request at /{id}/balance directly.
 *
 * Call flow:
 *   Client → GET /account/1/balance (gateway :8085)
 *   Gateway strips "/account" → forwards GET /1/balance to account-service :8082
 *   Account-service calls user-service :8081/users/1 → extracts balance
 */
@RestController
public class AccountController {

    private final RestTemplate restTemplate;
    private final String userServiceBaseUrl;

    public AccountController(RestTemplate restTemplate,
                             @Value("${user-service.base-url}") String userServiceBaseUrl) {
        this.restTemplate = restTemplate;
        this.userServiceBaseUrl = userServiceBaseUrl;
    }

    /**
     * GET /{id}/balance  (public-facing: /account/{id}/balance via gateway)
     * Calls user-service GET /users/{id} and returns the user's balance.
     * Returns 404 if the user does not exist in user-service.
     */
    @GetMapping("/{id}/balance")
    public ResponseEntity<Integer> getBalance(@PathVariable("id") Long id) {
        try {
            @SuppressWarnings("unchecked")
            Map<String, Object> user = restTemplate.getForObject(
                    userServiceBaseUrl + "/users/" + id, Map.class);

            if (user == null) {
                return ResponseEntity.notFound().build();
            }

            Integer balance = (Integer) user.get("balance");
            return ResponseEntity.ok(balance);

        } catch (HttpClientErrorException.NotFound e) {
            return ResponseEntity.notFound().build();
        }
    }
}
