package com.banking.application.dto;

import java.time.OffsetDateTime;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ProfileUpdateRequestDto {
    private Long id;
    private Long userId;
    private String requestedEmail;
    private String requestedMobile;
    private String requestedUsername;
    private String status;
    private String remarks;
    private OffsetDateTime requestedAt;
    private Long reviewedById;
    private OffsetDateTime reviewedAt;
}
