package com.banking.application.repository;

import com.banking.application.entity.Transaction;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.UUID;

public interface TransactionRepository extends JpaRepository<Transaction, UUID> {
    Page<Transaction> findBySenderAccountIdOrReceiverAccountId(Long senderAccountId, Long receiverAccountId, Pageable pageable);
}
