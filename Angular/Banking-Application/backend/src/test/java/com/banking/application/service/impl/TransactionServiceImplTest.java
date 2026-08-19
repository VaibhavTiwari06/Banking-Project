package com.banking.application.service.impl;

import com.banking.application.constants.ErrorMessages;
import com.banking.application.dto.TransactionDto;
import com.banking.application.entity.Account;
import com.banking.application.entity.Transaction;
import com.banking.application.exception.BusinessException;
import com.banking.application.exception.ResourceNotFoundException;
import com.banking.application.mapper.AppMapper;
import com.banking.application.repository.AccountRepository;
import com.banking.application.repository.TransactionRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

class TransactionServiceImplTest {

    @Mock
    private AccountRepository accountRepository;

    @Mock
    private TransactionRepository transactionRepository;

    @Mock
    private AppMapper mapper;

    @InjectMocks
    private TransactionServiceImpl transactionService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        transactionService = new TransactionServiceImpl(accountRepository, transactionRepository, mapper);
        transactionService.setMinimumBalance(BigDecimal.valueOf(1000));
    }

    @Test
    void transfer_shouldThrowWhenSenderNotFound() {
        when(accountRepository.findById(1L)).thenReturn(Optional.empty());

        ResourceNotFoundException exception = assertThrows(ResourceNotFoundException.class,
                () -> transactionService.transfer(1L, 2L, BigDecimal.valueOf(100), "test"));

        assertEquals(ErrorMessages.ACCOUNT_NOT_FOUND, exception.getMessage());
    }

    @Test
    void transfer_shouldThrowWhenSameAccount() {
        BusinessException exception = assertThrows(BusinessException.class,
                () -> transactionService.transfer(1L, 1L, BigDecimal.valueOf(100), "test"));
        assertEquals(ErrorMessages.ACCOUNT_SAME_TRANSFER, exception.getMessage());
    }

    @Test
    void transfer_shouldThrowWhenInsufficientBalance() {
        Account sender = new Account();
        sender.setId(1L);
        sender.setBalance(BigDecimal.valueOf(1500));
        when(accountRepository.findById(1L)).thenReturn(Optional.of(sender));
        when(accountRepository.findById(2L)).thenReturn(Optional.of(new Account()));

        BusinessException exception = assertThrows(BusinessException.class,
                () -> transactionService.transfer(1L, 2L, BigDecimal.valueOf(600), "test"));

        assertEquals(ErrorMessages.INSUFFICIENT_BALANCE, exception.getMessage());
    }

    @Test
    void transfer_shouldSaveTransactionWhenSuccessful() {
        Account sender = new Account();
        sender.setId(1L);
        sender.setBalance(BigDecimal.valueOf(5000));
        Account receiver = new Account();
        receiver.setId(2L);
        receiver.setBalance(BigDecimal.valueOf(1000));
        Transaction transaction = new Transaction();
        TransactionDto expectedDto = new TransactionDto();

        when(accountRepository.findById(1L)).thenReturn(Optional.of(sender));
        when(accountRepository.findById(2L)).thenReturn(Optional.of(receiver));
        when(transactionRepository.save(any(Transaction.class))).thenReturn(transaction);
        when(mapper.toTransactionDto(transaction)).thenReturn(expectedDto);

        TransactionDto result = transactionService.transfer(1L, 2L, BigDecimal.valueOf(1000), "test");

        assertNotNull(result);
        verify(accountRepository, times(2)).save(any(Account.class));
        verify(transactionRepository, times(1)).save(any(Transaction.class));
    }

    @Test
    void findTransactionsForAccount_shouldReturnPage() {
        TransactionDto dto = new TransactionDto();
        Page<Transaction> page = new PageImpl<>(List.of(new Transaction()));
        when(transactionRepository.findBySenderAccountIdOrReceiverAccountId(anyLong(), anyLong(), any(Pageable.class))).thenReturn(page);
        when(mapper.toTransactionDto(any(Transaction.class))).thenReturn(dto);

        Page<TransactionDto> result = transactionService.findTransactionsForAccount(1L, PageRequest.of(0, 10));

        assertEquals(1, result.getTotalElements());
    }
}
