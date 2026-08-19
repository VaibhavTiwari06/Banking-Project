// package com.bank.BankingApplication;
// public class BankService {
//     private BankRepository repository;

//     public BankService(BankRepository repository) {
//         this.repository = repository;
//     }

//     public void deposit(String accountNumber, double amount) {
//         BankAccount account = repository.findByAccountNumber(accountNumber);
//         account.setBalance(account.getBalance() + amount);
//         repository.save(account);
//     }

//     public void withdraw(String accountNumber, double amount) {
//         BankAccount account = repository.findByAccountNumber(accountNumber);
//         if (account.getBalance() < amount) {
//             // repository.save(account);
//             throw new IllegalArgumentException("Insufficient funds");
//         }
//         account.setBalance(account.getBalance() - amount);
//         repository.save(account);
//     }
// }
package com.bank.BankingApplication;

import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

@Service
public class BankService {

    private final BankRepository repository;

    public BankService(BankRepository repository) {
        this.repository = repository;
    }

    @Cacheable(value = "accounts", key = "#accountNumber")
    public BankAccount getAccount(String accountNumber) {

        System.out.println("Fetching account from database...");

        return repository.findByAccountNumber(accountNumber);
    }

    @CacheEvict(value = "accounts", key = "#accountNumber")
    public void deposit(String accountNumber, double amount) {

        BankAccount account =
                repository.findByAccountNumber(accountNumber);

        account.setBalance(account.getBalance() + amount);

        repository.save(account);
    }

    @CacheEvict(value = "accounts", key = "#accountNumber")
    public void withdraw(String accountNumber, double amount) {

        BankAccount account =
                repository.findByAccountNumber(accountNumber);

        if (account.getBalance() < amount) {
            throw new IllegalArgumentException("Insufficient funds");
        }

        account.setBalance(account.getBalance() - amount);

        repository.save(account);
    }
}