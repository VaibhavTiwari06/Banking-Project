package com.bank.BankingApplication;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/bank")
public class BankController {

    private final BankService service;

    public BankController(BankService service) {
        this.service = service;
    }

    @GetMapping("/account/{accountNumber}")
    public BankAccount getAccount(
            @PathVariable String accountNumber) {

        return service.getAccount(accountNumber);
    }

    @PostMapping("/deposit/{accountNumber}/{amount}")
    public String deposit(
            @PathVariable String accountNumber,
            @PathVariable double amount) {

        service.deposit(accountNumber, amount);

        return "Deposit successful";
    }

    @PostMapping("/withdraw/{accountNumber}/{amount}")
    public String withdraw(
            @PathVariable String accountNumber,
            @PathVariable double amount) {

        service.withdraw(accountNumber, amount);

        return "Withdrawal successful";
    }
}