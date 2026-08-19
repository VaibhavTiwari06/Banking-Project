package com.banking.application.controller;

import com.banking.application.dto.NotificationDto;
import com.banking.application.payload.ApiResponse;
import com.banking.application.service.NotificationService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.time.OffsetDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/notifications")
@RequiredArgsConstructor
public class NotificationController {

    private final NotificationService notificationService;

    @GetMapping("/user/{userId}")
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN','ROLE_BANK_USER','ROLE_ACCOUNT_USER')")
    public ResponseEntity<ApiResponse<List<NotificationDto>>> getNotificationsForUser(@PathVariable Long userId) {
        List<NotificationDto> notifications = notificationService.findByRecipientUserId(userId);
        return ResponseEntity.ok(new ApiResponse<>(OffsetDateTime.now(), 200, "Notifications retrieved successfully.", notifications));
    }

    @PatchMapping("/{id}/seen")
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN','ROLE_BANK_USER','ROLE_ACCOUNT_USER')")
    public ResponseEntity<ApiResponse<Object>> markAsSeen(@PathVariable Long id) {
        notificationService.markAsSeen(id);
        return ResponseEntity.ok(new ApiResponse<>(OffsetDateTime.now(), 200, "Notification marked as seen.", null));
    }
}
