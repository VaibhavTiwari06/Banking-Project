package com.banking.application.dto;

import java.math.BigDecimal;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class AccountDto {
    private Long id;
    private String accountNumber;
    private String ifsc;
    private String branch;
    private BigDecimal balance;
    private String status;
    private String accountType;
    private Long userId;
}
