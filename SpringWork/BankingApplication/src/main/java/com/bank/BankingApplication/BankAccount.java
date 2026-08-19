// package com.bank.BankingApplication;
// public class BankAccount {
//     private String accountNumber;
//     private double balance;

//     public BankAccount(String accountNumber, double balance) {
//         this.accountNumber = accountNumber;
//         this.balance = balance;
//     }

//     public String getAccountNumber() { return accountNumber; }
//     public double getBalance() { return balance; }
//     public void setBalance(double balance) { this.balance = balance; }
// }
package com.bank.BankingApplication;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.io.Serializable;

@Entity
@Table(name = "bank_accounts")
public class BankAccount implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    private String accountNumber;

    private double balance;

    public BankAccount() {
    }

    public BankAccount(String accountNumber, double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }
}