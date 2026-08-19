package com.banking.application.service.impl;

import com.banking.application.constants.ErrorMessages;
import com.banking.application.dto.ProfileUpdateRequestDto;
import com.banking.application.entity.ProfileUpdateRequest;
import com.banking.application.entity.User;
import com.banking.application.exception.ResourceNotFoundException;
import com.banking.application.mapper.AppMapper;
import com.banking.application.repository.ProfileUpdateRequestRepository;
import com.banking.application.repository.UserRepository;
import com.banking.application.service.ProfileUpdateRequestService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.OffsetDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class ProfileUpdateRequestServiceImpl implements ProfileUpdateRequestService {

    private final ProfileUpdateRequestRepository requestRepository;
    private final UserRepository userRepository;
    private final AppMapper mapper;

    @Override
    public ProfileUpdateRequestDto createRequest(ProfileUpdateRequest request) {
        User user = userRepository.findById(request.getUser().getId())
                .orElseThrow(() -> new ResourceNotFoundException(ErrorMessages.USER_NOT_FOUND));
        request.setUser(user);
        request.setStatus("PENDING");
        request.setRequestedAt(OffsetDateTime.now());
        return mapper.toProfileUpdateRequestDto(requestRepository.save(request));
    }

    @Override
    public ProfileUpdateRequestDto approveRequest(Long requestId, Long reviewerId) {
        ProfileUpdateRequest request = requestRepository.findById(requestId)
                .orElseThrow(() -> new ResourceNotFoundException(ErrorMessages.REQUEST_NOT_FOUND));
        User reviewer = userRepository.findById(reviewerId)
                .orElseThrow(() -> new ResourceNotFoundException(ErrorMessages.USER_NOT_FOUND));

        request.setStatus("APPROVED");
        request.setReviewedBy(reviewer);
        request.setReviewedAt(OffsetDateTime.now());

        User user = request.getUser();
        if (request.getRequestedEmail() != null) {
            user.setEmail(request.getRequestedEmail());
        }
        if (request.getRequestedMobile() != null) {
            user.setMobile(request.getRequestedMobile());
        }
        if (request.getRequestedUsername() != null) {
            user.setUsername(request.getRequestedUsername());
        }

        userRepository.save(user);
        return mapper.toProfileUpdateRequestDto(requestRepository.save(request));
    }

    @Override
    public ProfileUpdateRequestDto rejectRequest(Long requestId, Long reviewerId, String remarks) {
        ProfileUpdateRequest request = requestRepository.findById(requestId)
                .orElseThrow(() -> new ResourceNotFoundException(ErrorMessages.REQUEST_NOT_FOUND));
        User reviewer = userRepository.findById(reviewerId)
                .orElseThrow(() -> new ResourceNotFoundException(ErrorMessages.USER_NOT_FOUND));

        request.setStatus("REJECTED");
        request.setReviewedBy(reviewer);
        request.setReviewedAt(OffsetDateTime.now());
        request.setRemarks(remarks);

        return mapper.toProfileUpdateRequestDto(requestRepository.save(request));
    }

    @Override
    public List<ProfileUpdateRequestDto> findByUserId(Long userId) {
        return requestRepository.findByUserId(userId).stream()
                .map(mapper::toProfileUpdateRequestDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<ProfileUpdateRequestDto> findByStatus(String status) {
        return requestRepository.findByStatus(status).stream()
                .map(mapper::toProfileUpdateRequestDto)
                .collect(Collectors.toList());
    }
}
