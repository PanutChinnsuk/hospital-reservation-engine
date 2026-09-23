package com.panut.hospital_reservation_engine.application.backend.users.sessions.twofactors.session.service;

import com.panut.hospital_reservation_engine.application.backend.users.sessions.twofactors.session.TwoFactorSessionEntityManager;
import com.panut.hospital_reservation_engine.application.property.TwoFactorSessionProperty;
import com.panut.hospital_reservation_engine.infrastructure.model.TwoFactorCode;
import com.panut.hospital_reservation_engine.infrastructure.model.User;
import com.panut.hospital_reservation_engine.infrastructure.model.sharedmodel.TwoFactorSession;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@Slf4j
public class TwoFactorSessionCreateService {
    private final TwoFactorSessionEntityManager twoFactorSessionEntityManager;
    private final TwoFactorSessionProperty twoFactorSessionProperty;

    public TwoFactorSessionCreateService(TwoFactorSessionEntityManager twoFactorSessionEntityManager,
                                         TwoFactorSessionProperty twoFactorSessionProperty) {
        this.twoFactorSessionEntityManager = twoFactorSessionEntityManager;
        this.twoFactorSessionProperty = twoFactorSessionProperty;
    }


    public TwoFactorSession createSession(final TwoFactorCode twoFactorCode,
                                          final User user,
                                          final String clientAddress,
                                          final UUID userSessionJwtIndividualKey) {
        TwoFactorSession twoFactorSession = twoFactorSessionEntityManager.save(
            TwoFactorSession.builder()
                    .twoFactorCode(twoFactorCode)
                    .user(user)
                    .clientAddress(clientAddress)
                    .expiresAt(twoFactorSessionProperty.getExpiry())
                    .userSessionJwtIndividualKey(userSessionJwtIndividualKey)
                    .build()
        );

        log.info("Created two factor session.");

        return twoFactorSession;
    }
}
