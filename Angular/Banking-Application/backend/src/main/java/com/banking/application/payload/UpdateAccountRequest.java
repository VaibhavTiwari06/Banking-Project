package com.banking.application.payload;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class UpdateAccountRequest {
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
}
