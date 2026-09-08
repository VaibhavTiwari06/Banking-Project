package com.demo.accountservice.consumer;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class TransactionKafkaConsumer {

    private static final Logger log = LoggerFactory.getLogger(TransactionKafkaConsumer.class);

    @KafkaListener(topics = "transactions", groupId = "account-service")
    public void consume(String message) {
        // Notification pattern – log the event
        log.info("Received Kafka event: {}", message);
        // Event-Carried State Transfer: parse & update balance here
    }
}
