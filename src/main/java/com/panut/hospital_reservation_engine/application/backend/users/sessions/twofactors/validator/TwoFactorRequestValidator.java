package com.panut.hospital_reservation_engine.application.backend.users.sessions.twofactors.validator;

import com.panut.hospital_reservation_engine.core.model.infolist.twofactor.TwoFactorTypeEnum;
import com.panut.hospital_reservation_engine.infrastructure.exception.BusinessException;
import org.springframework.stereotype.Component;

import java.util.EnumSet;

@Component
public class TwoFactorRequestValidator {

    public static final EnumSet<TwoFactorTypeEnum> confirmVerificationTwoFactorTypes =
            EnumSet.of(TwoFactorTypeEnum.PASSWORD_CHANGE,
                    TwoFactorTypeEnum.EMAIL_VERIFICATION);


    public void validateIsConfirmVerificationType(final TwoFactorTypeEnum fromRequest) {
        if (!confirmVerificationTwoFactorTypes.contains(fromRequest)) {
            throw new BusinessException("Request's two factor type is not allowed" +
                    " for this operation.");
        }
    }

}
