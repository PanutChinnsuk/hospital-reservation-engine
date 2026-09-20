package com.panut.hospital_reservation_engine.application.backend.users.sessions.twofactors.session.service;

import com.panut.hospital_reservation_engine.application.CurrentUser;
import com.panut.hospital_reservation_engine.application.backend.users.sessions.twofactors.session.validator.TwoFactorSessionValidator;
import com.panut.hospital_reservation_engine.application.backend.users.sessions.validator.AuthenticationSessionValidator;
import com.panut.hospital_reservation_engine.core.model.infolist.twofactor.TwoFactorTypeEnum;
import com.panut.hospital_reservation_engine.infrastructure.model.User;
import com.panut.hospital_reservation_engine.infrastructure.model.sharedmodel.TwoFactorSession;
import com.panut.hospital_reservation_engine.infrastructure.model.user.UserModel;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class TwoFactorVerificationService {
    private final AuthenticationSessionValidator authenticationSessionValidator;
    private final TwoFactorSessionValidator twoFactorSessionValidator;


    public TwoFactorVerificationService(AuthenticationSessionValidator authenticationSessionValidator,
                                        TwoFactorSessionValidator twoFactorSessionValidator) {
        this.authenticationSessionValidator = authenticationSessionValidator;
        this.twoFactorSessionValidator = twoFactorSessionValidator;
    }

    private final long EXPECTED_VERSION = 0L;

    public void verifyTwoFactorSession(TwoFactorSession twoFactorSession,
                                       String clientAddress,
                                       String code,
                                       TwoFactorTypeEnum fromIdentifier) {
        UUID currentUserId = CurrentUser.isNotAuthenticated()
                ? twoFactorSession.getUser().getUserId()
                : CurrentUser.getCurrentUser().getUserId();

        authenticationSessionValidator
                .validateAuthenticationSession(twoFactorSession,
                        currentUserId,
                        EXPECTED_VERSION,
                        clientAddress);
        twoFactorSessionValidator.validateSameType(fromIdentifier, twoFactorSession);
        twoFactorSessionValidator.validateCode(code, twoFactorSession);

        twoFactorSession.revoke();
    }
}
