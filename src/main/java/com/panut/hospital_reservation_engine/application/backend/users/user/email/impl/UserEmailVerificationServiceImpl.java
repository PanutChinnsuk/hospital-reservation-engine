package com.panut.hospital_reservation_engine.application.backend.users.user.email.impl;

import com.panut.hospital_reservation_engine.api.data.authentication.TwoFactorVerificationData;
import com.panut.hospital_reservation_engine.application.CurrentUser;
import com.panut.hospital_reservation_engine.application.backend.users.sessions.twofactors.grantedaction.RequiredAction;
import com.panut.hospital_reservation_engine.application.backend.users.sessions.twofactors.grantedaction.service.GrantedVerifiedActionService;
import com.panut.hospital_reservation_engine.application.backend.users.sessions.twofactors.session.service.TwoFactorVerificationService;
import com.panut.hospital_reservation_engine.application.backend.users.user.query.UserFinder;
import com.panut.hospital_reservation_engine.core.model.infolist.twofactor.TwoFactorTypeEnum;
import com.panut.hospital_reservation_engine.infrastructure.model.UserEmail;
import com.panut.hospital_reservation_engine.infrastructure.model.sharedmodel.TwoFactorSession;
import jakarta.annotation.Nullable;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@Slf4j
public class UserEmailVerificationServiceImpl {
    private final TwoFactorVerificationService twoFactorVerificationService;
    private final UserFinder userFinder;

    public UserEmailVerificationServiceImpl(TwoFactorVerificationService twoFactorVerificationService,
                                            UserFinder userFinder) {
        this.twoFactorVerificationService = twoFactorVerificationService;
        this.userFinder = userFinder;
    }


    public UserEmail verifyUserEmail(final TwoFactorVerificationData data,
                                     final String userSessionJwt) {
        TwoFactorSession session = twoFactorVerificationService
                .verifyFromRequest(data, TwoFactorTypeEnum.EMAIL_VERIFICATION,
                        userSessionJwt);


        UserEmail userEmail = session.getUser().getUserEmail();

        userEmail.verify();

        log.info("Verified email.");
        return userEmail;
    }
}
