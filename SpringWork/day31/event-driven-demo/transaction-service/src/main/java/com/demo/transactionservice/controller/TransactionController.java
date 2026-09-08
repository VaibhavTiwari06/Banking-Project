package com.demo.transactionservice.controller;

import com.demo.transactionservice.config.RabbitConfig;
import com.demo.transactionservice.model.Transaction;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/transaction")
public class TransactionController {

    private final KafkaTemplate<String, String> kafkaTemplate;
    private final RabbitTemplate rabbitTemplate;

    public TransactionController(KafkaTemplate<String, String> kafkaTemplate,
                                 RabbitTemplate rabbitTemplate) {
        this.kafkaTemplate = kafkaTemplate;
        this.rabbitTemplate = rabbitTemplate;
    }

    // Kafka producer
    @PostMapping
    public String createTransaction(@RequestBody Transaction tx) {
        kafkaTemplate.send("transactions", String.valueOf(tx.getUserId()), tx.toString());
        return "Transaction submitted via Kafka: " + tx.getId();
    }

    // RabbitMQ producer
    @PostMapping("/rabbit")
    public String createTransactionRabbit(@RequestBody Transaction tx) {
        rabbitTemplate.convertAndSend(RabbitConfig.EXCHANGE, RabbitConfig.ROUTING_KEY, tx);
        return "Transaction submitted via RabbitMQ: " + tx.getId();
    }
}
