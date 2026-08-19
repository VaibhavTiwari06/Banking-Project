package com.banking.application.controller;

import com.banking.application.dto.ProfileUpdateRequestDto;
import com.banking.application.entity.ProfileUpdateRequest;
import com.banking.application.entity.User;
import com.banking.application.payload.ApiResponse;
import com.banking.application.service.ProfileUpdateRequestService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.time.OffsetDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/profile-requests")
@RequiredArgsConstructor
public class ProfileUpdateRequestController {

    private final ProfileUpdateRequestService requestService;

    @PostMapping
    @PreAuthorize("hasAuthority('ROLE_ACCOUNT_USER')")
    public ResponseEntity<ApiResponse<ProfileUpdateRequestDto>> createRequest(@Valid @RequestBody ProfileUpdateRequestDto requestDto) {
        ProfileUpdateRequest request = new ProfileUpdateRequest();
        User user = new User();
        user.setId(requestDto.getUserId());
        request.setUser(user);
        request.setRequestedEmail(requestDto.getRequestedEmail());
        request.setRequestedMobile(requestDto.getRequestedMobile());
        request.setRequestedUsername(requestDto.getRequestedUsername());
        ProfileUpdateRequestDto result = requestService.createRequest(request);
        return ResponseEntity.ok(new ApiResponse<>(OffsetDateTime.now(), 200, "Profile update request created.", result));
    }

    @PatchMapping("/{id}/approve")
    @PreAuthorize("hasAuthority('ROLE_BANK_USER')")
    public ResponseEntity<ApiResponse<ProfileUpdateRequestDto>> approveRequest(@PathVariable Long id,
                                                                               @RequestParam Long reviewerId) {
        ProfileUpdateRequestDto result = requestService.approveRequest(id, reviewerId);
        return ResponseEntity.ok(new ApiResponse<>(OffsetDateTime.now(), 200, "Profile update request approved.", result));
    }

    @PatchMapping("/{id}/reject")
    @PreAuthorize("hasAuthority('ROLE_BANK_USER')")
    public ResponseEntity<ApiResponse<ProfileUpdateRequestDto>> rejectRequest(@PathVariable Long id,
                                                                              @RequestParam Long reviewerId,
                                                                              @RequestParam String remarks) {
        ProfileUpdateRequestDto result = requestService.rejectRequest(id, reviewerId, remarks);
        return ResponseEntity.ok(new ApiResponse<>(OffsetDateTime.now(), 200, "Profile update request rejected.", result));
    }

    @GetMapping("/user/{userId}")
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN','ROLE_BANK_USER','ROLE_ACCOUNT_USER')")
    public ResponseEntity<ApiResponse<List<ProfileUpdateRequestDto>>> getRequestsByUser(@PathVariable Long userId) {
        List<ProfileUpdateRequestDto> requests = requestService.findByUserId(userId);
        return ResponseEntity.ok(new ApiResponse<>(OffsetDateTime.now(), 200, "Profile update requests retrieved successfully.", requests));
    }

    @GetMapping("/status/{status}")
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN','ROLE_BANK_USER')")
    public ResponseEntity<ApiResponse<List<ProfileUpdateRequestDto>>> getRequestsByStatus(@PathVariable String status) {
        List<ProfileUpdateRequestDto> requests = requestService.findByStatus(status);
        return ResponseEntity.ok(new ApiResponse<>(OffsetDateTime.now(), 200, "Profile update requests retrieved successfully.", requests));
    }
}
