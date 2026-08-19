package com.banking.application.service.impl;

import com.banking.application.constants.ErrorMessages;
import com.banking.application.dto.NotificationDto;
import com.banking.application.entity.Notification;
import com.banking.application.entity.User;
import com.banking.application.exception.ResourceNotFoundException;
import com.banking.application.mapper.AppMapper;
import com.banking.application.repository.NotificationRepository;
import com.banking.application.repository.UserRepository;
import com.banking.application.service.NotificationService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class NotificationServiceImpl implements NotificationService {

    private final NotificationRepository notificationRepository;
    private final UserRepository userRepository;
    private final AppMapper mapper;

    @Override
    public NotificationDto createNotification(Long recipientUserId, String title, String message) {
        User user = userRepository.findById(recipientUserId)
                .orElseThrow(() -> new ResourceNotFoundException(ErrorMessages.USER_NOT_FOUND));
        Notification notification = new Notification();
        notification.setRecipientUser(user);
        notification.setTitle(title);
        notification.setMessage(message);
        notification.setSeen(false);
        return mapper.toNotificationDto(notificationRepository.save(notification));
    }

    @Override
    public List<NotificationDto> findByRecipientUserId(Long recipientUserId) {
        return notificationRepository.findByRecipientUserIdOrderByCreatedAtDesc(recipientUserId).stream()
                .map(mapper::toNotificationDto)
                .collect(Collectors.toList());
    }

    @Override
    public void markAsSeen(Long notificationId) {
        Notification notification = notificationRepository.findById(notificationId)
                .orElseThrow(() -> new ResourceNotFoundException("Notification not found."));
        notification.setSeen(true);
        notificationRepository.save(notification);
    }
}
