package com.panut.hospital_reservation_engine.infrastructure.aop.aspects;

import com.panut.hospital_reservation_engine.application.backend.auditlog.service.AuditLogService;
import com.panut.hospital_reservation_engine.infrastructure.aop.anno.auditlog.Audited;
import com.panut.hospital_reservation_engine.infrastructure.aop.anno.param.EntityId;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
@Aspect
public class AuditedAspect {
    private final AuditLogService auditLogService;

    public AuditedAspect(AuditLogService auditLogService) {
        this.auditLogService = auditLogService;
    }




    @Around("@annotation(anno)")
    public Object auditAspect(ProceedingJoinPoint proceedingJoinPoint,
                              Audited anno) throws Throwable {

        UUID entityId = AspectParamGetter.getExpectedParameter(UUID.class,
                EntityId.class, proceedingJoinPoint);

        auditLogService.log(anno.action(),
                anno.entityName(), entityId);


        return proceedingJoinPoint.proceed();
    }

}
