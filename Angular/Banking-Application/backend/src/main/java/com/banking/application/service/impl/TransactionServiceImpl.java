package com.banking.application.service.impl;

import com.banking.application.constants.ErrorMessages;
import com.banking.application.dto.TransactionDto;
import com.banking.application.entity.Account;
import com.banking.application.entity.Transaction;
import com.banking.application.enums.TransactionType;
import com.banking.application.exception.BusinessException;
import com.banking.application.exception.ResourceNotFoundException;
import com.banking.application.mapper.AppMapper;
import com.banking.application.repository.AccountRepository;
import com.banking.application.repository.TransactionRepository;
import com.banking.application.service.TransactionService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.OffsetDateTime;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Transactional
public class TransactionServiceImpl implements TransactionService {

    private final AccountRepository accountRepository;
    private final TransactionRepository transactionRepository;
    private final AppMapper mapper;

    @Value("${app.minimum-balance}")
    private BigDecimal minimumBalance;

    void setMinimumBalance(BigDecimal minimumBalance) {
        this.minimumBalance = minimumBalance;
    }

    @Override
    public TransactionDto transfer(Long senderAccountId, Long receiverAccountId, BigDecimal amount, String remarks) {
        if (senderAccountId.equals(receiverAccountId)) {
            throw new BusinessException(ErrorMessages.ACCOUNT_SAME_TRANSFER);
        }
        validateAmount(amount);

        Account sender = accountRepository.findById(senderAccountId)
                .orElseThrow(() -> new ResourceNotFoundException(ErrorMessages.ACCOUNT_NOT_FOUND));
        Account receiver = accountRepository.findById(receiverAccountId)
                .orElseThrow(() -> new ResourceNotFoundException(ErrorMessages.ACCOUNT_NOT_FOUND));

        validateBalance(sender, amount);

        sender.setBalance(sender.getBalance().subtract(amount));
        receiver.setBalance(receiver.getBalance().add(amount));

        accountRepository.save(sender);
        accountRepository.save(receiver);

        Transaction transaction = new Transaction();
        transaction.setSenderAccount(sender);
        transaction.setReceiverAccount(receiver);
        transaction.setAmount(amount);
        transaction.setTransactionType(TransactionType.TRANSFER.name());
        transaction.setStatus("COMPLETED");
        transaction.setRemarks(remarks);
        transaction.setCreatedAt(OffsetDateTime.now());

        return mapper.toTransactionDto(transactionRepository.save(transaction));
    }

    @Override
    public TransactionDto withdraw(Long accountId, BigDecimal amount, String remarks) {
        validateAmount(amount);
        Account account = accountRepository.findById(accountId)
                .orElseThrow(() -> new ResourceNotFoundException(ErrorMessages.ACCOUNT_NOT_FOUND));
        validateBalance(account, amount);

        account.setBalance(account.getBalance().subtract(amount));
        accountRepository.save(account);

        Transaction transaction = new Transaction();
        transaction.setSenderAccount(account);
        transaction.setReceiverAccount(null);
        transaction.setAmount(amount);
        transaction.setTransactionType(TransactionType.WITHDRAWAL.name());
        transaction.setStatus("COMPLETED");
        transaction.setRemarks(remarks);
        transaction.setCreatedAt(OffsetDateTime.now());

        return mapper.toTransactionDto(transactionRepository.save(transaction));
    }

    @Override
    public TransactionDto deposit(Long accountId, BigDecimal amount, String remarks) {
        validateAmount(amount);
        Account account = accountRepository.findById(accountId)
                .orElseThrow(() -> new ResourceNotFoundException(ErrorMessages.ACCOUNT_NOT_FOUND));

        account.setBalance(account.getBalance().add(amount));
        accountRepository.save(account);

        Transaction transaction = new Transaction();
        transaction.setSenderAccount(null);
        transaction.setReceiverAccount(account);
        transaction.setAmount(amount);
        transaction.setTransactionType(TransactionType.DEPOSIT.name());
        transaction.setStatus("COMPLETED");
        transaction.setRemarks(remarks);
        transaction.setCreatedAt(OffsetDateTime.now());

        return mapper.toTransactionDto(transactionRepository.save(transaction));
    }

    @Override
    public Page<TransactionDto> findTransactionsForAccount(Long accountId, Pageable pageable) {
        return transactionRepository.findBySenderAccountIdOrReceiverAccountId(accountId, accountId, pageable)
                .map(mapper::toTransactionDto);
    }

    @Override
    public TransactionDto findById(UUID transactionId) {
        return transactionRepository.findById(transactionId)
                .map(mapper::toTransactionDto)
                .orElseThrow(() -> new ResourceNotFoundException(ErrorMessages.TRANSACTION_NOT_FOUND));
    }

    private void validateAmount(BigDecimal amount) {
        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new BusinessException(ErrorMessages.INVALID_AMOUNT);
        }
    }

    private void validateBalance(Account account, BigDecimal amount) {
        if (account.getBalance().subtract(amount).compareTo(minimumBalance) < 0) {
            throw new BusinessException(ErrorMessages.INSUFFICIENT_BALANCE);
        }
    }
}
