package com.panut.hospital_reservation_engine.application.backend.auditlog.service;

import com.panut.hospital_reservation_engine.infrastructure.aop.anno.auditlog.Audited;
import com.panut.hospital_reservation_engine.infrastructure.aop.anno.param.EntityId;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
public class AuditLogProxy {


    @Audited(action = "TestAction", entityName = "TestEntityName")
    public void callAnnotation(@EntityId UUID entityId) {
    }
}
