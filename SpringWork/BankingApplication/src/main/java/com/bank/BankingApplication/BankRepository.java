package com.bank.BankingApplication;
public interface BankRepository {
    BankAccount findByAccountNumber(String accountNumber);
    void save(BankAccount account);
}