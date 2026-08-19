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
public class RefreshTokenDto {
    private Long id;
    private String token;
    private Long userId;
    private OffsetDateTime expiresAt;
    private OffsetDateTime createdAt;
}
