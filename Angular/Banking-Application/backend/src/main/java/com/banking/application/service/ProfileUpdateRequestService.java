package com.banking.application.service;

import com.banking.application.dto.ProfileUpdateRequestDto;
import com.banking.application.entity.ProfileUpdateRequest;
import java.util.List;

public interface ProfileUpdateRequestService {
    ProfileUpdateRequestDto createRequest(ProfileUpdateRequest request);
    ProfileUpdateRequestDto approveRequest(Long requestId, Long reviewerId);
    ProfileUpdateRequestDto rejectRequest(Long requestId, Long reviewerId, String remarks);
    List<ProfileUpdateRequestDto> findByUserId(Long userId);
    List<ProfileUpdateRequestDto> findByStatus(String status);
}
