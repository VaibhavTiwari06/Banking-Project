package com.banking.application.service;

import com.banking.application.dto.TransactionDto;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import java.math.BigDecimal;
import java.util.UUID;

public interface TransactionService {
    TransactionDto transfer(Long senderAccountId, Long receiverAccountId, BigDecimal amount, String remarks);
    TransactionDto withdraw(Long accountId, BigDecimal amount, String remarks);
    TransactionDto deposit(Long accountId, BigDecimal amount, String remarks);
    Page<TransactionDto> findTransactionsForAccount(Long accountId, Pageable pageable);
    TransactionDto findById(UUID transactionId);
}
