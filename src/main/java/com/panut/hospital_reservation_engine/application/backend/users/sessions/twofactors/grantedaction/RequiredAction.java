package com.panut.hospital_reservation_engine.application.backend.users.sessions.twofactors.grantedaction;

import com.panut.hospital_reservation_engine.core.model.infolist.twofactor.TwoFactorTypeEnum;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public final class RequiredAction {

    public static TwoFactorTypeEnum userEmailVerification() {
        return TwoFactorTypeEnum.EMAIL_VERIFICATION;
    }
}
