package com.panut.hospital_reservation_engine.application.backend.auditlog.service;

import com.panut.hospital_reservation_engine.application.CurrentUser;
import com.panut.hospital_reservation_engine.infrastructure.aop.anno.UseCurrentUserIdIfProvidedUserIdIsNull;
import com.panut.hospital_reservation_engine.infrastructure.aop.anno.param.AutofillUserIdIfNull;
import com.panut.hospital_reservation_engine.infrastructure.model.AuditLog;
import com.panut.hospital_reservation_engine.infrastructure.repository.AuditLogRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
@Slf4j
public class AuditLogService {
    private final AuditLogRepository auditLogRepository;

    public AuditLogService(AuditLogRepository auditLogRepository) {
        this.auditLogRepository = auditLogRepository;
    }


    private String toStringFromUUID(UUID any) {
        return any == null
                ? null
                : any.toString();
    }

    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public AuditLog log(final String action,
                    final String entityName,
                    final UUID entityId) {
        UUID userId = CurrentUser.getCurrentUserIdNullable();



        AuditLog auditLog = AuditLog.builder()
                .userId(toStringFromUUID(userId))
                .action(action)
                .entityName(entityName)
                .entityId(toStringFromUUID(entityId))
                .build();


        log.info("Created audit log.");
        return auditLogRepository.save(auditLog);
    }

}
