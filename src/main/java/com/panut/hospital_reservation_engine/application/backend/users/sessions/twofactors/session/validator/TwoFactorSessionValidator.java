package com.panut.hospital_reservation_engine.application.backend.users.sessions.twofactors.session.validator;

import com.panut.hospital_reservation_engine.application.encoder.EncoderService;
import com.panut.hospital_reservation_engine.core.model.infolist.twofactor.TwoFactorTypeEnum;
import com.panut.hospital_reservation_engine.infrastructure.exception.BusinessException;
import com.panut.hospital_reservation_engine.infrastructure.exception.InvalidCredential;
import com.panut.hospital_reservation_engine.infrastructure.model.sharedmodel.TwoFactorSession;
import org.springframework.stereotype.Component;

import java.util.EnumSet;
import java.util.UUID;

@Component
public class TwoFactorSessionValidator {
    private final EncoderService encoderService;

    public TwoFactorSessionValidator(EncoderService encoderService) {
        this.encoderService = encoderService;
    }

    private final EnumSet<TwoFactorTypeEnum> skipUserSessionJwtIndividualKeyCheck
            = EnumSet.of(TwoFactorTypeEnum.LOGIN_2FA);


    public void validateSameType(TwoFactorTypeEnum fromIdentifier,
                                 TwoFactorSession twoFactorSession,
                                 TwoFactorTypeEnum requiredTwoFactorType) {
        TwoFactorTypeEnum fromServer = twoFactorSession.getTwoFactorCode()
                .getTwoFactorTypeEnum();

        System.out.println(fromIdentifier);
        System.out.println(fromServer);
        System.out.println(requiredTwoFactorType);

        boolean serverAndIdentifierNotMatched = !fromServer.equals(fromIdentifier);
        boolean serverAndRequiredNotMatched = !fromServer.equals(requiredTwoFactorType);

        if (serverAndIdentifierNotMatched || serverAndRequiredNotMatched) {


            throw new BusinessException("Mismatched two factor type.");
        }
    }

    public void validateBelongToUserSession(TwoFactorSession twoFactorSession,
                                            UUID userSessionJwtIndividualKey) {
        TwoFactorTypeEnum fromServer = twoFactorSession.getTwoFactorCode()
                .getTwoFactorTypeEnum();

        if (skipUserSessionJwtIndividualKeyCheck.contains(fromServer)) return;

        if (!twoFactorSession.getUserSessionJwtIndividualKey()
                .equals(userSessionJwtIndividualKey)) {
            throw new BusinessException("Two factor session does not belong to current " +
                    "user session.");
        }
    }

    public void validateCode(String fromUser,
                             TwoFactorSession twoFactorSession) {
        String hashed = twoFactorSession.getTwoFactorCode().getCode();
        if (!encoderService.isRawEqualHashed(fromUser, hashed)) {
            throw new InvalidCredential("Incorrect two factor code.");
        }
    }
}
