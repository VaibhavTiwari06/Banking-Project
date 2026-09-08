package com.example.transaction.controller;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Transaction Controller
 *
 * Gateway route:
 *
 * Client
 *   GET /transaction/1
 *        |
 *        ↓
 * Gateway :8080
 *        |
 *        | stripPrefix(1)
 *        ↓
 * Transaction Service :8083
 *        |
 *        ↓
 * GET /1
 *
 * This service intentionally does NOT use:
 * @RequestMapping("/transaction")
 *
 * because the Gateway removes the "/transaction" prefix.
 */
@RestController
public class TransactionController {

    private static final DateTimeFormatter FMT =
            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

    /**
     * In-memory transaction store.
     *
     * Key   = userId
     * Value = list of transactions
     */
    private final Map<Long, List<String>> store =
            new ConcurrentHashMap<>();

    /**
     * Constructor creates some demo transaction data.
     */
    public TransactionController() {

        // Transactions for User 1
        List<String> rajTxns = new ArrayList<>();

        rajTxns.add(
                "TXN1001 - Debit 500 [" + fmt(-3) + "]"
        );

        rajTxns.add(
                "TXN1002 - Credit 2000 [" + fmt(-2) + "]"
        );

        store.put(1L, rajTxns);

        // Transactions for User 2
        List<String> janeTxns = new ArrayList<>();

        janeTxns.add(
                "TXN2001 - Credit 5000 [" + fmt(-5) + "]"
        );

        janeTxns.add(
                "TXN2002 - Debit 300 [" + fmt(-1) + "]"
        );

        store.put(2L, janeTxns);
    }

    /**
     * GET /{userId}
     *
     * Example direct request:
     *
     * GET http://localhost:8083/1
     *
     * Example through Gateway:
     *
     * GET http://localhost:8080/transaction/1
     *
     * Gateway strips "/transaction" and forwards:
     *
     * GET http://localhost:8083/1
     */
    @GetMapping("/{userId}")
    public List<String> getTransactions(
            @PathVariable("userId") Long userId) {

        return store.getOrDefault(
                userId,
                List.of()
        );
    }

    /**
     * POST /{userId}
     *
     * Example through Gateway:
     *
     * POST http://localhost:8080/transaction/1
     *
     * Request body:
     *
     * {
     *     "description": "Debit 100"
     * }
     */
    @PostMapping("/{userId}")
    @ResponseStatus(HttpStatus.CREATED)
    public String addTransaction(
            @PathVariable("userId") Long userId,
            @RequestBody Map<String, String> body) {

        String description =
                body.getOrDefault(
                        "description",
                        "Transaction"
                );

        String entry =
                description + " [" + fmt(0) + "]";

        store.computeIfAbsent(
                userId,
                key -> new ArrayList<>()
        ).add(entry);

        return entry;
    }

    /**
     * Generates transaction timestamp.
     *
     * @param daysOffset number of days relative to today
     */
    private static String fmt(int daysOffset) {

        return LocalDateTime.now()
                .plusDays(daysOffset)
                .format(FMT);
    }
}