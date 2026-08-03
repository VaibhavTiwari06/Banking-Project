package com.bank.BankingApplication;
public class BankService {
    private BankRepository repository;

    public BankService(BankRepository repository) {
        this.repository = repository;
    }

    public void deposit(String accountNumber, double amount) {
        BankAccount account = repository.findByAccountNumber(accountNumber);
        account.setBalance(account.getBalance() + amount);
        repository.save(account);
    }

    public void withdraw(String accountNumber, double amount) {
        BankAccount account = repository.findByAccountNumber(accountNumber);
        if (account.getBalance() < amount) {
            // repository.save(account);
            throw new IllegalArgumentException("Insufficient funds");
        }
        account.setBalance(account.getBalance() - amount);
        repository.save(account);
    }
}