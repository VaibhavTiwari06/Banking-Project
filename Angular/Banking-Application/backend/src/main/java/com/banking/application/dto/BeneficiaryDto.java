package com.banking.application.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class BeneficiaryDto {
    private Long id;
    private Long ownerAccountId;
    private String beneficiaryAccountNumber;
    private String beneficiaryName;
    private String ifsc;
}
