package com.banking.application.service.impl;

import com.banking.application.constants.ErrorMessages;
import com.banking.application.dto.AccountDto;
import com.banking.application.entity.Account;
import com.banking.application.entity.User;
import com.banking.application.exception.ResourceNotFoundException;
import com.banking.application.mapper.AppMapper;
import com.banking.application.repository.AccountRepository;
import com.banking.application.repository.UserRepository;
import com.banking.application.service.AccountService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class AccountServiceImpl implements AccountService {

    private final AccountRepository accountRepository;
    private final UserRepository userRepository;
    private final AppMapper mapper;

    @Override
    public AccountDto createAccount(Account account) {
        User user = userRepository.findById(account.getUser().getId())
                .orElseThrow(() -> new ResourceNotFoundException(ErrorMessages.USER_NOT_FOUND));
        account.setUser(user);
        return mapper.toAccountDto(accountRepository.save(account));
    }

    @Override
    public AccountDto updateAccount(Long id, Account account) {
        Account existing = accountRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(ErrorMessages.ACCOUNT_NOT_FOUND));
        existing.setBranch(account.getBranch());
        existing.setIfsc(account.getIfsc());
        existing.setStatus(account.getStatus());
        existing.setAccountType(account.getAccountType());
        return mapper.toAccountDto(accountRepository.save(existing));
    }

    @Override
    public void deleteAccount(Long id) {
        if (!accountRepository.existsById(id)) {
            throw new ResourceNotFoundException(ErrorMessages.ACCOUNT_NOT_FOUND);
        }
        accountRepository.deleteById(id);
    }

    @Override
    public AccountDto findById(Long id) {
        return accountRepository.findById(id)
                .map(mapper::toAccountDto)
                .orElseThrow(() -> new ResourceNotFoundException(ErrorMessages.ACCOUNT_NOT_FOUND));
    }

    @Override
    public List<AccountDto> findByUserId(Long userId) {
        return accountRepository.findAllByUserId(userId).stream()
                .map(mapper::toAccountDto)
                .collect(Collectors.toList());
    }
}
