package com.banking.application.util;

public final class AccountMaskUtil {

    private AccountMaskUtil() {
    }

    public static String maskAccountNumber(String accountNumber) {
        if (accountNumber == null || accountNumber.length() <= 4) {
            return accountNumber;
        }
        int length = accountNumber.length();
        String visible = accountNumber.substring(length - 4);
        return "XXXXXXXX" + visible;
    }
}
