package com.banking.application.controller;

import com.banking.application.dto.TransactionDto;
import com.banking.application.payload.ApiResponse;
import com.banking.application.payload.TransactionRequest;
import com.banking.application.service.TransactionService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.time.OffsetDateTime;

@RestController
@RequestMapping("/api/transactions")
@RequiredArgsConstructor
public class TransactionController {

    private final TransactionService transactionService;

    @PostMapping("/transfer")
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN','ROLE_BANK_USER','ROLE_ACCOUNT_USER')")
    public ResponseEntity<ApiResponse<TransactionDto>> transfer(@Valid @RequestBody TransactionRequest request) {
        TransactionDto transaction = transactionService.transfer(request.getAccountId(), request.getReceiverAccountId(), request.getAmount(), request.getRemarks());
        return ResponseEntity.ok(new ApiResponse<>(OffsetDateTime.now(), 200, "Transfer completed successfully.", transaction));
    }

    @PostMapping("/withdraw")
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN','ROLE_BANK_USER','ROLE_ACCOUNT_USER')")
    public ResponseEntity<ApiResponse<TransactionDto>> withdraw(@Valid @RequestBody TransactionRequest request) {
        TransactionDto transaction = transactionService.withdraw(request.getAccountId(), request.getAmount(), request.getRemarks());
        return ResponseEntity.ok(new ApiResponse<>(OffsetDateTime.now(), 200, "Withdrawal completed successfully.", transaction));
    }

    @PostMapping("/deposit")
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN','ROLE_BANK_USER','ROLE_ACCOUNT_USER')")
    public ResponseEntity<ApiResponse<TransactionDto>> deposit(@Valid @RequestBody TransactionRequest request) {
        TransactionDto transaction = transactionService.deposit(request.getAccountId(), request.getAmount(), request.getRemarks());
        return ResponseEntity.ok(new ApiResponse<>(OffsetDateTime.now(), 200, "Deposit completed successfully.", transaction));
    }

    @GetMapping("/account/{accountId}")
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN','ROLE_BANK_USER','ROLE_ACCOUNT_USER')")
    public ResponseEntity<ApiResponse<Page<TransactionDto>>> getTransactionsForAccount(
            @PathVariable Long accountId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size) {
        Pageable pageable = PageRequest.of(page, size);
        Page<TransactionDto> transactions = transactionService.findTransactionsForAccount(accountId, pageable);
        return ResponseEntity.ok(new ApiResponse<>(OffsetDateTime.now(), 200, "Transactions fetched successfully.", transactions));
    }
}
