package com.banking.application.service.impl;

import com.banking.application.dto.RefreshTokenDto;
import com.banking.application.entity.RefreshToken;
import com.banking.application.entity.User;
import com.banking.application.exception.ResourceNotFoundException;
import com.banking.application.mapper.AppMapper;
import com.banking.application.repository.RefreshTokenRepository;
import com.banking.application.repository.UserRepository;
import com.banking.application.service.RefreshTokenService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.OffsetDateTime;

@Service
@RequiredArgsConstructor
@Transactional
public class RefreshTokenServiceImpl implements RefreshTokenService {

    private final RefreshTokenRepository refreshTokenRepository;
    private final UserRepository userRepository;
    private final AppMapper mapper;

    @Override
    public RefreshTokenDto createRefreshToken(Long userId, String token, OffsetDateTime expiresAt) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found."));
        RefreshToken refreshToken = new RefreshToken();
        refreshToken.setUser(user);
        refreshToken.setToken(token);
        refreshToken.setExpiresAt(expiresAt);
        return mapper.toRefreshTokenDto(refreshTokenRepository.save(refreshToken));
    }

    @Override
    public void deleteByToken(String token) {
        refreshTokenRepository.deleteByToken(token);
    }

    @Override
    public RefreshTokenDto findByToken(String token) {
        return refreshTokenRepository.findByToken(token)
                .map(mapper::toRefreshTokenDto)
                .orElseThrow(() -> new ResourceNotFoundException("Refresh token not found."));
    }
}
