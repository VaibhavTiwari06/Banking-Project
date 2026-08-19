package com.banking.application.service;

import com.banking.application.dto.AuditLogDto;
import java.util.List;

public interface AuditLogService {
    AuditLogDto createAudit(String action, String entityName, String entityId, String details, Long actorUserId);
    List<AuditLogDto> findByActorUserId(Long actorUserId);
}
