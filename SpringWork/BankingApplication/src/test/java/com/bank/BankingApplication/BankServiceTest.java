package com.bank.BankingApplication;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class BankServiceTest {

    @Test
    void testDeposit() {
        // Arrange
        BankRepository mockRepo = Mockito.mock(BankRepository.class);
        BankAccount account = new BankAccount("123", 500.0);
        when(mockRepo.findByAccountNumber("123")).thenReturn(account);

        BankService service = new BankService(mockRepo);

        // Act
        service.deposit("123", 200.0);

        // Assert
        assertEquals(700.0, account.getBalance());
        verify(mockRepo).save(account);
    }

    @Test
    void testWithdrawSuccess() {
        // Arrange
        BankRepository mockRepo = Mockito.mock(BankRepository.class);
        BankAccount account = new BankAccount("123", 500.0);
        when(mockRepo.findByAccountNumber("123")).thenReturn(account);

        BankService service = new BankService(mockRepo);

        // Act
        service.withdraw("123", 200.0);

        // Assert
        assertEquals(300.0, account.getBalance());
        verify(mockRepo).save(account);
    }

    @Test
    void testWithdrawInsufficientFunds() {
        // Arrange
        BankRepository mockRepo = Mockito.mock(BankRepository.class);
        BankAccount account = new BankAccount("123", 100.0);
        when(mockRepo.findByAccountNumber("123")).thenReturn(account);

        BankService service = new BankService(mockRepo);

        // Act & Assert
        Exception ex = assertThrows(IllegalArgumentException.class,
                () -> service.withdraw("123", 200.0));

        assertEquals("Insufficient funds", ex.getMessage());
        verify(mockRepo, never()).save(account);
    }
}