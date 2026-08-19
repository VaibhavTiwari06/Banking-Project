package com.banking.application.controller;

import com.banking.application.dto.AccountDto;
import com.banking.application.entity.Account;
import com.banking.application.entity.User;
import com.banking.application.payload.ApiResponse;
import com.banking.application.payload.CreateAccountRequest;
import com.banking.application.payload.UpdateAccountRequest;
import com.banking.application.service.AccountService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.time.OffsetDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/accounts")
@RequiredArgsConstructor
public class AccountController {

    private final AccountService accountService;

    @PostMapping
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN','ROLE_BANK_USER')")
    public ResponseEntity<ApiResponse<AccountDto>> createAccount(@Valid @RequestBody CreateAccountRequest request) {
        Account account = new Account();
        account.setIfsc(request.getIfsc());
        account.setBranch(request.getBranch());
        account.setAccountType(request.getAccountType());
        account.setStatus(request.getStatus());
        account.setBalance(request.getInitialBalance());
        User user = new User();
        user.setId(request.getUserId());
        account.setUser(user);
        AccountDto created = accountService.createAccount(account);
        return ResponseEntity.ok(new ApiResponse<>(OffsetDateTime.now(), 200, "Account created successfully.", created));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN','ROLE_BANK_USER')")
    public ResponseEntity<ApiResponse<AccountDto>> updateAccount(@PathVariable Long id,
                                                                 @Valid @RequestBody UpdateAccountRequest request) {
        Account account = new Account();
        account.setIfsc(request.getIfsc());
        account.setBranch(request.getBranch());
        account.setAccountType(request.getAccountType());
        account.setStatus(request.getStatus());
        AccountDto updated = accountService.updateAccount(id, account);
        return ResponseEntity.ok(new ApiResponse<>(OffsetDateTime.now(), 200, "Account updated successfully.", updated));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN','ROLE_BANK_USER')")
    public ResponseEntity<ApiResponse<Object>> deleteAccount(@PathVariable Long id) {
        accountService.deleteAccount(id);
        return ResponseEntity.ok(new ApiResponse<>(OffsetDateTime.now(), 200, "Account deleted successfully.", null));
    }

    @GetMapping("/user/{userId}")
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN','ROLE_BANK_USER','ROLE_ACCOUNT_USER')")
    public ResponseEntity<ApiResponse<List<AccountDto>>> findByUserId(@PathVariable Long userId) {
        List<AccountDto> accounts = accountService.findByUserId(userId);
        return ResponseEntity.ok(new ApiResponse<>(OffsetDateTime.now(), 200, "Accounts fetched successfully.", accounts));
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN','ROLE_BANK_USER','ROLE_ACCOUNT_USER')")
    public ResponseEntity<ApiResponse<AccountDto>> findById(@PathVariable Long id) {
        AccountDto account = accountService.findById(id);
        return ResponseEntity.ok(new ApiResponse<>(OffsetDateTime.now(), 200, "Account fetched successfully.", account));
    }
}
