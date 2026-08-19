package com.banking.application.audit;

import com.banking.application.security.CustomUserDetails;
import com.banking.application.service.AuditLogService;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Aspect
@Component
@RequiredArgsConstructor
public class AuditAspect {

    private final AuditLogService auditLogService;
    private final HttpServletRequest request;

    @AfterReturning(pointcut = "@annotation(auditAction)", returning = "result")
    public void logAudit(JoinPoint joinPoint, AuditAction auditAction, Object result) {
        Long actorUserId = getAuthenticatedUserId().orElse(null);
        String entity = auditAction.entity();
        String details = joinPoint.getSignature().toShortString() + " | request=" + request.getMethod() + " " + request.getRequestURI();
        auditLogService.createAudit(auditAction.action(), entity, actorUserId != null ? actorUserId.toString() : "UNKNOWN", details, actorUserId == null ? 0L : actorUserId);
    }

    private Optional<Long> getAuthenticatedUserId() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication != null && authentication.getPrincipal() instanceof CustomUserDetails) {
            return Optional.of(((CustomUserDetails) authentication.getPrincipal()).getId());
        }
        return Optional.empty();
    }
}
