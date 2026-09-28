package com.panut.hospital_reservation_engine.integration.audit;

import com.panut.hospital_reservation_engine.application.backend.auditlog.service.AuditLogProxy;
import com.panut.hospital_reservation_engine.application.backend.auditlog.service.AuditLogService;
import com.panut.hospital_reservation_engine.infrastructure.model.AuditLog;
import com.panut.hospital_reservation_engine.integration.IntegrationDevTest;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.context.bean.override.mockito.MockitoSpyBean;
import org.springframework.transaction.annotation.Transactional;

import java.util.concurrent.atomic.AtomicReference;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doAnswer;
import static org.mockito.Mockito.verify;

@Transactional
public class AuditLogTest implements IntegrationDevTest {
    @MockitoSpyBean
    private AuditLogService auditLogService;

    @Autowired
    private AuditLogProxy auditLogProxy;



    @Test
    public void auditLogTest() {

        AtomicReference<AuditLog> auditLog = new AtomicReference<>();

        doAnswer(a -> {
            Object obj = a.callRealMethod();
            auditLog.set((AuditLog) obj);
            return obj;
        }).when(auditLogService).log(any(),
                any(), any());

        auditLogProxy.callAnnotation(null);
        verify(auditLogService).log(any(),any(),any());

        AuditLog log = auditLog.get();
        Assertions.assertNotNull(log);

    }
}
