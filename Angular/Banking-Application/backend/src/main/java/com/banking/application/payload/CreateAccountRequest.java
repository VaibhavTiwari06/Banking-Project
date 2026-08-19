package com.banking.application.payload;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.math.BigDecimal;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class CreateAccountRequest {
    @NotBlank
    @Size(max = 20)
    private String ifsc;

    @NotBlank
    @Size(max = 100)
    private String branch;

    @NotBlank
    @Size(max = 50)
    private String accountType;

    @NotBlank
    @Size(max = 20)
    private String status;

    @NotNull
    private Long userId;

    @NotNull
    private BigDecimal initialBalance;
}
