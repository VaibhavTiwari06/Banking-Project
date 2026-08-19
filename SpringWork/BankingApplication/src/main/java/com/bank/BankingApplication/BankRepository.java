package com.bank.BankingApplication;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BankRepository extends JpaRepository<BankAccount, String> {

    BankAccount findByAccountNumber(String accountNumber);
}