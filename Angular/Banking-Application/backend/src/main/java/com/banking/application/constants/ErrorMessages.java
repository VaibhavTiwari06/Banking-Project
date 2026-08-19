package com.banking.application.constants;

public final class ErrorMessages {
    private ErrorMessages() {
    }

    public static final String USER_NOT_FOUND = "User not found.";
    public static final String ACCOUNT_NOT_FOUND = "Account not found.";
    public static final String ROLE_NOT_FOUND = "Role not found.";
    public static final String TRANSACTION_NOT_FOUND = "Transaction not found.";
    public static final String REQUEST_NOT_FOUND = "Profile update request not found.";
    public static final String INSUFFICIENT_BALANCE = "Insufficient balance for this transaction.";
    public static final String INVALID_TRANSFER = "Invalid transfer request.";
    public static final String INVALID_AMOUNT = "Amount must be greater than zero.";
    public static final String ACCOUNT_SAME_TRANSFER = "Cannot transfer to the same account.";
    public static final String MINIMUM_BALANCE_REQUIRED = "Account must maintain minimum balance after transaction.";
}
