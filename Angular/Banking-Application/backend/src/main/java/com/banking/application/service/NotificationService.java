package com.banking.application.service;

import com.banking.application.dto.NotificationDto;
import java.util.List;

public interface NotificationService {
    NotificationDto createNotification(Long recipientUserId, String title, String message);
    List<NotificationDto> findByRecipientUserId(Long recipientUserId);
    void markAsSeen(Long notificationId);
}
