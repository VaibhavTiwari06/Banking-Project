package com.banking.application.service;

import com.banking.application.dto.AccountDto;
import com.banking.application.entity.Account;
import java.util.List;

public interface AccountService {
    AccountDto createAccount(Account account);
    AccountDto updateAccount(Long id, Account account);
    void deleteAccount(Long id);
    AccountDto findById(Long id);
    List<AccountDto> findByUserId(Long userId);
}
