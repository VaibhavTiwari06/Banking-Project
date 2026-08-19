package com.banking.application.service.impl;

import com.banking.application.dto.AuditLogDto;
import com.banking.application.entity.AuditLog;
import com.banking.application.entity.User;
import com.banking.application.exception.ResourceNotFoundException;
import com.banking.application.mapper.AppMapper;
import com.banking.application.repository.AuditLogRepository;
import com.banking.application.repository.UserRepository;
import com.banking.application.service.AuditLogService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class AuditLogServiceImpl implements AuditLogService {

    private final AuditLogRepository auditLogRepository;
    private final UserRepository userRepository;
    private final AppMapper mapper;

    @Override
    public AuditLogDto createAudit(String action, String entityName, String entityId, String details, Long actorUserId) {
        User actor = userRepository.findById(actorUserId)
                .orElseThrow(() -> new ResourceNotFoundException("Actor user not found."));
        AuditLog auditLog = new AuditLog();
        auditLog.setActorUser(actor);
        auditLog.setAction(action);
        auditLog.setEntityName(entityName);
        auditLog.setEntityId(entityId);
        auditLog.setDetails(details);
        return mapper.toAuditLogDto(auditLogRepository.save(auditLog));
    }

    @Override
    public List<AuditLogDto> findByActorUserId(Long actorUserId) {
        return auditLogRepository.findByActorUserId(actorUserId).stream()
                .map(mapper::toAuditLogDto)
                .collect(Collectors.toList());
    }
}
