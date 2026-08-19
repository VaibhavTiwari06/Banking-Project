package com.banking.application.service;

import com.banking.application.dto.RefreshTokenDto;

public interface RefreshTokenService {
    RefreshTokenDto createRefreshToken(Long userId, String token, java.time.OffsetDateTime expiresAt);
    void deleteByToken(String token);
    RefreshTokenDto findByToken(String token);
}
