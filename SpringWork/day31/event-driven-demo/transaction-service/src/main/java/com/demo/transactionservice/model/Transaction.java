package com.demo.transactionservice.model;

import java.io.Serializable;

public class Transaction implements Serializable {

    private Long id;
    private Long userId;
    private Double amount;

    public Transaction() {}

    public Transaction(Long id, Long userId, Double amount) {
        this.id = id;
        this.userId = userId;
        this.amount = amount;
    }

    public Long getId()             { return id; }
    public Long getUserId()         { return userId; }
    public Double getAmount()       { return amount; }

    public void setId(Long id)           { this.id = id; }
    public void setUserId(Long userId)   { this.userId = userId; }
    public void setAmount(Double amount) { this.amount = amount; }

    @Override
    public String toString() {
        return "Transaction{id=" + id + ", userId=" + userId + ", amount=" + amount + "}";
    }
}
