package com.panut.hospital_reservation_engine.application.backend.users.sessions.twofactors.session.validator;

import com.panut.hospital_reservation_engine.core.model.infolist.twofactor.TwoFactorTypeEnum;
import com.panut.hospital_reservation_engine.infrastructure.exception.BusinessException;
import com.panut.hospital_reservation_engine.infrastructure.exception.InvalidCredential;
import com.panut.hospital_reservation_engine.infrastructure.model.sharedmodel.TwoFactorSession;
import org.springframework.stereotype.Component;

@Component
public class TwoFactorSessionValidator {


    public void validateSameType(TwoFactorTypeEnum fromIdentifier,
                                 TwoFactorSession twoFactorSession) {
        if (!twoFactorSession.getTwoFactorCode()
                .getTwoFactorTypeEnum().equals(fromIdentifier)) {
            throw new BusinessException("Mismatched two factor type.");
        }
    }

    public void validateCode(String fromUser,
                             TwoFactorSession twoFactorSession) {
        if (!twoFactorSession.getTwoFactorCode().getCode().equals(fromUser)) {
            throw new InvalidCredential("Incorrect two factor code.");
        }
    }
}
