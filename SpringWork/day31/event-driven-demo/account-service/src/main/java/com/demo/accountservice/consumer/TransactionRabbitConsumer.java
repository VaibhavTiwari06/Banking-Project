package com.demo.accountservice.consumer;

import com.demo.accountservice.model.Transaction;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

@Component
public class TransactionRabbitConsumer {

    private static final Logger log = LoggerFactory.getLogger(TransactionRabbitConsumer.class);

    // In-memory idempotency store (replace with Redis/DB for production)
    private final Set<Long> processedTransactions =
            Collections.synchronizedSet(new HashSet<>());

    // Simulated account balance
    private double balance = 1000.0;

    @RabbitListener(queues = "transaction-queue")
    public void receive(Transaction tx) {
        log.info("Received RabbitMQ event: {}", tx);

        // Idempotency check – skip duplicate events (Saga pattern guard)
        if (processedTransactions.contains(tx.getId())) {
            log.warn("Duplicate transaction ignored: id={}", tx.getId());
            return;
        }

        // Event-Carried State Transfer – update balance
        balance -= tx.getAmount();
        processedTransactions.add(tx.getId());
        log.info("Balance updated. Transaction id={} amount={} newBalance={}",
                tx.getId(), tx.getAmount(), balance);
    }
}
