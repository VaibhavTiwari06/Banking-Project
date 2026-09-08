# README — Event-Driven Demo

## Overview

Two Spring Boot services communicate asynchronously:

| Service             | Port | Role                        |
|---------------------|------|-----------------------------|
| transaction-service | 8080 | Kafka + RabbitMQ **Producer** |
| account-service     | 8081 | Kafka + RabbitMQ **Consumer** |

---

## Step 1 — Start Infrastructure

```bash
cd event-driven-demo
docker-compose up -d
```

| Component  | Address                          |
|------------|----------------------------------|
| Kafka      | localhost:9092                   |
| Zookeeper  | localhost:2181                   |
| RabbitMQ   | localhost:5672                   |
| Rabbit UI  | http://localhost:15672 (guest/guest) |

---

## Step 2 — Run transaction-service (Producer)

```bash
cd transaction-service
mvn spring-boot:run
```

---

## Step 3 — Run account-service (Consumer)

```bash
cd account-service
mvn spring-boot:run
```

---

## Step 4 — Trigger a Transaction

### Via Kafka
```bash
curl -X POST http://localhost:8080/transaction \
  -H "Content-Type: application/json" \
  -d '{"id":1,"userId":101,"amount":500}'
```

### Via RabbitMQ
```bash
curl -X POST http://localhost:8080/transaction/rabbit \
  -H "Content-Type: application/json" \
  -d '{"id":2,"userId":101,"amount":200}'
```

---

## Step 5 — Observe Logs

**account-service console (Kafka):**
```
Received Kafka event: Transaction{id=1, userId=101, amount=500.0}
```

**account-service console (RabbitMQ):**
```
Received RabbitMQ event: Transaction{id=2, userId=101, amount=200.0}
Balance updated. Transaction id=2 amount=200.0 newBalance=800.0
```

**Idempotency (send same id twice):**
```
Duplicate transaction ignored: id=2
```

---

## Step 6 — RabbitMQ Management UI

1. Open http://localhost:15672
2. Login: `guest` / `guest`
3. Go to **Exchanges** → `transaction-exchange`
4. Go to **Queues** → `transaction-queue` — see message flow

---

## Concepts Demonstrated

| Concept                        | Where                                  |
|--------------------------------|----------------------------------------|
| Synchronous REST               | POST /transaction (HTTP response)      |
| Asynchronous Kafka             | KafkaTemplate.send → @KafkaListener   |
| Asynchronous RabbitMQ          | RabbitTemplate.send → @RabbitListener |
| Notification pattern           | Kafka consumer logs the event          |
| Event-Carried State Transfer   | RabbitMQ consumer updates balance      |
| Idempotency / Saga guard       | processedTransactions HashSet check    |
| Topics / Partitions / Groups   | topic=transactions, groupId=account-service |
| Exchange / Queue / Binding     | DirectExchange → transaction-queue     |
