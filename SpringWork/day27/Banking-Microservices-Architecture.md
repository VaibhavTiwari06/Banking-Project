# Banking Microservices — Architecture & Design Document

> **Stack:** Spring Boot 3.3.5 · Spring Cloud 2023.0.3 · Java 21 · Resilience4j 2.1.0

---

## Table of Contents

1. [Project Overview](#1-project-overview)
2. [Service Port Map](#2-service-port-map)
3. [Application Architecture](#3-application-architecture)
4. [Data Flow](#4-data-flow)
5. [Gateway Route Flow](#5-gateway-route-flow)
6. [Circuit Breaker](#6-circuit-breaker)
7. [JWT Authentication Filter](#7-jwt-authentication-filter)
8. [Request Aggregation — Dashboard](#8-request-aggregation--dashboard)
9. [Project File Structure](#9-project-file-structure)
10. [Dependencies](#10-dependencies)
11. [All API Endpoints](#11-all-api-endpoints)
12. [Known Limitations](#12-known-limitations)

---

## 1. Project Overview

This project implements a **banking microservices system** split across two Maven projects inside `day27/`:

| Project | Path | Description |
|---------|------|-------------|
| **user-service** | `Task1/` | Source of truth for User data (name, email, balance). Spring Boot + H2 + JPA. Runs standalone. |
| **banking-microservices** | `Task2/` | Maven multi-module project containing `account-service`, `transaction-service`, and `gateway-service`. |

---

## 2. Service Port Map

| Service | Port | Technology | Responsibility |
|---------|------|------------|----------------|
| user-service | **8081** | Spring MVC · H2 · JPA | Full CRUD on User entity. Pre-seeded by `DataSeeder`. |
| account-service | **8082** | Spring MVC · RestTemplate | Exposes `GET /{id}/balance`. Calls user-service for real balance. |
| transaction-service | **8083** | Spring MVC · ConcurrentHashMap | Exposes `GET /{userId}` and `POST /{userId}`. In-memory store. |
| gateway-service | **8085** | Spring Cloud Gateway · WebFlux | Single entry point — JWT filter, routing, circuit breaker, aggregation. |

> **Note:** Port 8080 is occupied by Apache httpd on this machine, so the gateway runs on **8085**.

---

## 3. Application Architecture

### 3.1 High-Level Architecture Diagram

```
┌─────────────────────────────────────────────────────────────┐
│                        CLIENT                               │
│              (Postman / Browser / curl)                     │
└────────────────────────────┬────────────────────────────────┘
                             │  HTTP  Authorization: Bearer <token>
                             ▼
┌─────────────────────────────────────────────────────────────┐
│                  gateway-service  :8085                     │
│                                                             │
│  ┌──────────────────────────────────────────────────────┐   │
│  │  JwtAuthFilter (GlobalFilter)                        │   │
│  │  Checks: Authorization header starts with "Bearer " │   │
│  │  Missing / wrong → 401 Unauthorized                  │   │
│  └───────────────────────┬──────────────────────────────┘   │
│                          │ pass                             │
│  ┌───────────────────────▼──────────────────────────────┐   │
│  │  RouteConfig  (RouteLocator Java DSL)                │   │
│  │                                                      │   │
│  │  /users/**         ──────────────────────► :8081     │   │
│  │  /account/**       ──stripPrefix(1)──────► :8082     │   │
│  │  /transaction/**   ──stripPrefix(1)                  │   │
│  │                       + CircuitBreaker ──► :8083     │   │
│  │                           │ OPEN                     │   │
│  │                           ▼                          │   │
│  │                  /fallback/transaction                │   │
│  │                                                      │   │
│  │  /dashboard/{id}   ──► DashboardController           │   │
│  │                         (WebClient fan-out)          │   │
│  └──────────────────────────────────────────────────────┘   │
└──────┬──────────────────┬──────────────────┬────────────────┘
       │                  │                  │
       ▼                  ▼                  ▼
┌────────────┐    ┌───────────────┐   ┌──────────────────┐
│user-service│    │account-service│   │transaction-svc   │
│   :8081    │◄───│    :8082      │   │    :8083         │
│            │    │  RestTemplate │   │ ConcurrentHashMap│
│ H2 + JPA   │    │               │   │ seeded for       │
│ User entity│    │  reads balance│   │ id=1, id=2       │
│ name       │    │  from :8081   │   │                  │
│ email      │    │               │   │                  │
│ balance    │    │               │   │                  │
└────────────┘    └───────────────┘   └──────────────────┘
```

### 3.2 Key Design Decisions

| Decision | Reason |
|----------|--------|
| Gateway on WebFlux (reactive) | Spring Cloud Gateway requires WebFlux — `RestTemplate` cannot be used inside the gateway; `WebClient` is used instead |
| `stripPrefix(1)` on account + transaction routes | Keeps microservices unaware of their public URL prefix — that is a gateway concern |
| user-service as source of truth for balance | Avoids data duplication — account-service reads live balance rather than storing it separately |
| `ConcurrentHashMap` in transaction-service | Thread-safe in-memory store sufficient for demo; swap with a database for production |

---

## 4. Data Flow

### 4.1 User CRUD Flow

```
Client
  │
  │  GET /users        → list all users
  │  GET /users/{id}   → get one user
  │  POST /users       → create user  { name, email, balance }
  │  DELETE /users/{id}→ delete user
  │
  ▼
gateway :8085
  │  JwtAuthFilter ✓
  │  Route: /users/** → no stripPrefix
  ▼
user-service :8081
  │
  ├── UserController
  │       └── UserService
  │               └── UserRepository (JpaRepository<User, Long>)
  │                       └── H2 in-memory DB  (table: users)
  │
  └── Response: User JSON  { id, name, email, balance }
```

### 4.2 Account Balance Flow

```
Client
  │
  │  GET /account/1/balance
  │
  ▼
gateway :8085
  │  JwtAuthFilter ✓
  │  Route: /account/**
  │  Filter: stripPrefix(1)  →  removes "/account"
  │  Forwards: GET /1/balance  →  account-service :8082
  ▼
account-service :8082
  │
  ├── AccountController  GET /{id}/balance
  │       └── RestTemplate.getForObject("http://localhost:8081/users/1")
  │                                           │
  │                                           ▼
  │                                    user-service :8081
  │                                    returns full User JSON
  │
  └── extracts user.get("balance") → returns Integer to client
```

### 4.3 Transaction Flow

```
Client
  │
  │  GET  /transaction/1           → list transactions
  │  POST /transaction/1           → add transaction  { description }
  │
  ▼
gateway :8085
  │  JwtAuthFilter ✓
  │  Route: /transaction/**
  │  Filters:
  │    1. stripPrefix(1)  →  removes "/transaction"
  │    2. CircuitBreaker(transactionCB)
  │         ├── CLOSED  → forwards GET /1 or POST /1 → transaction-service :8083
  │         └── OPEN    → skips downstream, calls /fallback/transaction
  │
  ├── CLOSED path:
  │     transaction-service :8083
  │       └── TransactionController
  │               └── ConcurrentHashMap<Long, List<String>>
  │                     id=1 → [TXN1001 - Debit 500, TXN1002 - Credit 2000]
  │                     id=2 → [TXN2001 - Credit 5000, TXN2002 - Debit 300]
  │
  └── OPEN path:
        FallbackController
          └── "Transaction service is currently unavailable. Please try later."
```

### 4.4 Dashboard Aggregation Flow

```
Client
  │
  │  GET /dashboard/1
  │
  ▼
gateway :8085
  │  JwtAuthFilter ✓
  │  DashboardController (handled inside gateway — no routing)
  │
  │  Mono.zip() fires BOTH calls IN PARALLEL:
  │
  ├──── WebClient → account-service :8082  GET /1/balance
  │                     └── returns: 2000
  │
  └──── WebClient → transaction-service :8083  GET /1
                        └── returns: ["TXN1001...", "TXN1002..."]
  │
  │  Both results arrive → merged into single Map
  │
  └── Response to client:
        {
          "accountId": 1,
          "balance": 2000,
          "transactions": [
            "TXN1001 - Debit  500  [2025-07-09 11:00]",
            "TXN1002 - Credit 2000 [2025-07-09 12:00]"
          ]
        }
```

---

## 5. Gateway Route Flow

All routes are defined in `RouteConfig.java` using the **Spring Cloud Gateway Java DSL** (`RouteLocatorBuilder`). No YAML routes — single source of truth.

```
Incoming request
      │
      ▼
 JwtAuthFilter  ──── no Bearer ──────────────────► 401 Unauthorized
      │
      │ Bearer present
      ▼
 Route matching  (first match wins, top-to-bottom)
      │
      ├── path = /users/**
      │     filters: none
      │     uri: http://localhost:8081
      │     service receives: /users/**  (unchanged)
      │
      ├── path = /account/**
      │     filters: stripPrefix(1)
      │     uri: http://localhost:8082
      │     service receives: /{id}/balance
      │                        ↑
      │                        /account stripped
      │
      ├── path = /transaction/**
      │     filters: stripPrefix(1)  +  CircuitBreaker(transactionCB)
      │     uri: http://localhost:8083
      │     service receives: /{userId}
      │                        ↑
      │                        /transaction stripped
      │     if OPEN → forward:/fallback/transaction
      │
      └── path = /dashboard/**
            handled by DashboardController (internal to gateway)
            no downstream routing needed
```

### Why `stripPrefix(1)`?

```
WITHOUT stripPrefix:
  Client calls:     GET /account/1/balance
  Gateway forwards: GET /account/1/balance  → account-service
  Service must map: @RequestMapping("/account")  ← path duplicated

WITH stripPrefix(1):
  Client calls:     GET /account/1/balance
  Gateway strips:   /account  (first segment)
  Gateway forwards: GET /1/balance  → account-service
  Service maps to:  GET /{id}/balance  ← clean, no duplication
```

The prefix (`/account`, `/transaction`) is a **routing concern** owned by the gateway. Microservices stay clean and can be moved behind a different prefix without changing any service code.

---

## 6. Circuit Breaker

Applied only to the **transaction route**. Uses Resilience4j configured in `gateway-service/application.yml`.

### State Machine

```
         failure rate ≥ 50%
  CLOSED ──────────────────────► OPEN
    ▲                              │
    │   probes succeed             │  wait 10s
    │                              ▼
  HALF-OPEN ◄─────────────── HALF-OPEN
  (3 probe calls allowed)
```

### Configuration

| Property | Value | Meaning |
|----------|-------|---------|
| `failure-rate-threshold` | 50% | Circuit opens when ≥50% of calls fail |
| `minimum-number-of-calls` | 5 | Needs at least 5 calls before it can trip |
| `wait-duration-in-open-state` | 10s | Stays OPEN 10s, then probes with HALF-OPEN |
| `permitted-calls-in-half-open-state` | 3 | 3 probe calls to decide if healthy |
| `sliding-window-type` | COUNT_BASED | Evaluates last N calls |
| `sliding-window-size` | 10 | N = 10 calls |

### Fallback

When circuit is **OPEN**, the gateway immediately calls `FallbackController.transactionFallback()`:

```
GET /fallback/transaction
→ "Transaction service is currently unavailable. Please try later."
```

No downstream call is made. Client gets a fast, user-friendly response.

---

## 7. JWT Authentication Filter

`JwtAuthFilter` implements `GlobalFilter` — applied to **every** request.

```
Request arrives
      │
      ▼
 Read header: Authorization
      │
      ├── null?          ──► setStatusCode(401) → setComplete()
      │
      ├── not "Bearer "? ──► setStatusCode(401) → setComplete()
      │
      └── starts with "Bearer "
                │
                ▼
           chain.filter(exchange)  ← request proceeds normally
```

> ⚠️ **Known Limitation:** This is a **Bearer-token presence check only**.  
> Cryptographic JWT signature verification, expiry validation, and claims parsing are **NOT** implemented.  
> Any string after `"Bearer "` (including `dummy-token`) is accepted.

---

## 8. Request Aggregation — Dashboard

`DashboardController` lives inside the gateway and demonstrates the **API Gateway Aggregation** pattern.

### Without Aggregation — 2 client calls

```
Client ──► GET /account/1/balance    → { balance: 2000 }
Client ──► GET /transaction/1        → [ "TXN1001...", "TXN1002..." ]
```

### With Aggregation — 1 client call

```
Client ──► GET /dashboard/1

           Gateway fans out IN PARALLEL (Mono.zip):
           ┌──► WebClient → :8082 GET /1/balance   → 2000
           └──► WebClient → :8083 GET /1           → ["TXN1001...", "TXN1002..."]

           Merged response:
           {
             "accountId": 1,
             "balance": 2000,
             "transactions": ["TXN1001 - Debit 500...", "TXN1002 - Credit 2000..."]
           }
```

### Why `WebClient` and not `RestTemplate`?

| | RestTemplate | WebClient |
|---|---|---|
| Runtime | Servlet (blocking) | Reactive / non-blocking |
| Compatible with WebFlux? | ❌ No | ✅ Yes |
| Parallel calls | Sequential only | `Mono.zip()` — true parallel |

Spring Cloud Gateway runs on **Spring WebFlux**. Using `RestTemplate` inside it would cause a runtime failure. `WebClient` is the correct reactive HTTP client.

---

## 9. Project File Structure

```
day27/
├── Banking-Microservices-Architecture.md       ← this document
│
├── Task1/                                      ← user-service (standalone)
│   ├── pom.xml  (Spring Boot 3.3.5, H2, JPA)
│   └── src/main/java/com/microservices/userservice/
│       ├── UserserviceApplication.java
│       ├── DataSeeder.java                     ← seeds Raj Sharma + Jane Doe
│       ├── model/
│       │   └── User.java                       ← id, name, email, balance
│       ├── repository/
│       │   └── UserRepository.java             ← JpaRepository<User, Long>
│       ├── service/
│       │   └── UserService.java
│       ├── controller/
│       │   └── UserController.java             ← GET/POST/DELETE /users
│       └── exception/
│           ├── UserNotFoundException.java
│           └── GlobalExceptionHandler.java
│
└── Task2/banking-microservices/                ← multi-module Maven
    ├── pom.xml                                 ← parent (Spring Cloud BOM)
    │
    ├── account-service/
    │   ├── pom.xml
    │   └── src/main/java/com/example/account/
    │       ├── AccountApplication.java
    │       ├── config/
    │       │   └── RestTemplateConfig.java     ← RestTemplate bean
    │       └── controller/
    │           └── AccountController.java      ← GET /{id}/balance
    │
    ├── transaction-service/
    │   ├── pom.xml
    │   └── src/main/java/com/example/transaction/
    │       ├── TransactionApplication.java
    │       └── controller/
    │           └── TransactionController.java  ← GET /{userId}, POST /{userId}
    │
    └── gateway-service/
        ├── pom.xml
        └── src/main/java/com/example/gateway/
            ├── GatewayApplication.java
            ├── config/
            │   └── RouteConfig.java            ← all route definitions
            ├── filter/
            │   └── JwtAuthFilter.java          ← GlobalFilter, Bearer check
            └── controller/
                ├── FallbackController.java     ← GET /fallback/transaction
                └── DashboardController.java    ← GET /dashboard/{id}, WebClient
```

---

## 10. Dependencies

### Parent POM (`Task2/banking-microservices/pom.xml`)

```xml
<spring-boot.version>3.3.5</spring-boot.version>
<spring-cloud.version>2023.0.3</spring-cloud.version>  <!-- Leyton release train -->
```

Spring Cloud `2023.0.3` (codename **Leyton**) is the correct compatible release train for Spring Boot 3.3.x.

### Per-Module Dependencies

| Module | Dependencies |
|--------|-------------|
| user-service | `spring-boot-starter-web`, `spring-boot-starter-data-jpa`, `h2` |
| account-service | `spring-boot-starter-web` (RestTemplate included) |
| transaction-service | `spring-boot-starter-web` |
| gateway-service | `spring-cloud-starter-gateway`, `spring-cloud-starter-circuitbreaker-reactor-resilience4j`, `spring-boot-starter-actuator` |

---

## 11. All API Endpoints

### Direct Access (no auth header needed)

| Method | URL | Response | Description |
|--------|-----|----------|-------------|
| `GET` | `http://localhost:8081/users` | `200` User[] | List all users |
| `GET` | `http://localhost:8081/users/{id}` | `200` User / `404` | Get user by id |
| `POST` | `http://localhost:8081/users` | `201` User | Create user |
| `DELETE` | `http://localhost:8081/users/{id}` | `204` / `404` | Delete user |
| `GET` | `http://localhost:8082/{id}/balance` | `200` Integer / `404` | Get balance (direct) |
| `GET` | `http://localhost:8083/{userId}` | `200` String[] | Get transactions (direct) |
| `POST` | `http://localhost:8083/{userId}` | `201` String | Add transaction (direct) |

### Via Gateway `:8085` — requires `Authorization: Bearer <any-string>`

| Method | Gateway URL | Forwards To | Description |
|--------|-------------|-------------|-------------|
| `GET` | `/users` | `:8081/users` | List all users |
| `GET` | `/users/{id}` | `:8081/users/{id}` | Get user by id |
| `POST` | `/users` | `:8081/users` | Create user `{ name, email, balance }` |
| `DELETE` | `/users/{id}` | `:8081/users/{id}` | Delete user |
| `GET` | `/account/{id}/balance` | `:8082/{id}/balance` | Get real balance |
| `GET` | `/transaction/{userId}` | `:8083/{userId}` | List transactions |
| `POST` | `/transaction/{userId}` | `:8083/{userId}` | Add transaction `{ description }` |
| `GET` | `/dashboard/{id}` | `:8082` + `:8083` | Aggregated balance + transactions |

### Test Commands (PowerShell)

```powershell
$h = @{ Authorization = "Bearer dummy-token" }

# Users
Invoke-WebRequest http://localhost:8085/users -Headers $h | Select -Expand Content

# Balance
Invoke-WebRequest http://localhost:8085/account/1/balance -Headers $h | Select -Expand Content

# Transactions
Invoke-WebRequest http://localhost:8085/transaction/1 -Headers $h | Select -Expand Content

# Dashboard (aggregated)
Invoke-WebRequest http://localhost:8085/dashboard/1 -Headers $h | Select -Expand Content

# 401 test (no header)
Invoke-WebRequest http://localhost:8085/account/1/balance -ErrorAction SilentlyContinue
```

### Startup Order

```powershell
# 1 — user-service MUST start first (account-service calls it)
java -jar Task1/target/userservice-0.0.1-SNAPSHOT.jar

# 2 — account-service
java -jar Task2/banking-microservices/account-service/target/account-service-1.0.0-SNAPSHOT.jar

# 3 — transaction-service
java -jar Task2/banking-microservices/transaction-service/target/transaction-service-1.0.0-SNAPSHOT.jar

# 4 — gateway (last)
java -jar Task2/banking-microservices/gateway-service/target/gateway-service-1.0.0-SNAPSHOT.jar
```

---

## 12. Known Limitations

| # | Limitation | Production Fix |
|---|------------|----------------|
| 1 | `JwtAuthFilter` does **Bearer presence check only** — no signature/expiry validation | Integrate a JWT library (e.g. `jjwt`) and validate signature + claims |
| 2 | `transaction-service` uses in-memory store — **data lost on restart** | Replace `ConcurrentHashMap` with a database (H2/PostgreSQL + JPA) |
| 3 | No service discovery — all URLs are **static `localhost`** | Add Spring Cloud Eureka or Consul |
| 4 | `account-service` uses **synchronous `RestTemplate`** — requires user-service to be up | Switch to `WebClient` with timeout + fallback |
| 5 | Gateway on port **8085** instead of 8080 | Stop Apache httpd or configure XAMPP to use a different port |
| 6 | **No HTTPS** — plain HTTP on localhost | Add TLS with a certificate (Let's Encrypt or self-signed for dev) |
| 7 | No **rate limiting** on gateway | Add `RequestRateLimiter` filter with Redis backend |

---

*Document generated for day27 Banking Microservices project.*
