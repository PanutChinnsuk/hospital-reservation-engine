package com.panut.hospital_reservation_engine.application.backend.users.recoverycode.validator;

import com.panut.hospital_reservation_engine.api.data.authentication.UserOneTimeRecoveryCodeData;
import com.panut.hospital_reservation_engine.application.encoder.EncoderService;
import com.panut.hospital_reservation_engine.infrastructure.exception.BusinessException;
import com.panut.hospital_reservation_engine.infrastructure.model.User;
import com.panut.hospital_reservation_engine.infrastructure.model.UserOneTimeRecoveryCode;
import org.springframework.stereotype.Component;

@Component
public class UserOneTimeRecoveryCodeValidator {
    private final EncoderService encoderService;



    public UserOneTimeRecoveryCodeValidator(EncoderService encoderService) {
        this.encoderService = encoderService;
    }


    public void validateCode(final User user,
                             final UserOneTimeRecoveryCodeData data,
                             final UserOneTimeRecoveryCode code) {
        String recoveryCode = data.getRecoveryCode();
        String recoveryPassword = data.getRecoveryPassword();


        if (!encoderService.isRawEqualHashed(recoveryPassword,
                user.getRecoveryPasswordHash())) {
            throw new BusinessException("Incorrect recovery password.");
        }

        if (!encoderService.isRawEqualHashed(recoveryCode,
                code.getCode())) {
            throw new BusinessException("Incorrect recovery code.");
        }
    }
}
