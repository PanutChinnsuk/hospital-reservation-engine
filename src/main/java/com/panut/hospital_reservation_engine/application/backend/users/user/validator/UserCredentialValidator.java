package com.panut.hospital_reservation_engine.application.backend.users.user.validator;

import com.panut.hospital_reservation_engine.api.data.users.credentials.PasswordChangeData;
import com.panut.hospital_reservation_engine.application.encoder.EncoderService;
import com.panut.hospital_reservation_engine.infrastructure.exception.BusinessException;
import com.panut.hospital_reservation_engine.infrastructure.model.User;
import org.springframework.stereotype.Component;

@Component
public class UserCredentialValidator {
    private final EncoderService encoderService;

    public UserCredentialValidator(EncoderService encoderService) {
        this.encoderService = encoderService;
    }


    public void validateNewPasswordMatchedOldPassword(final PasswordChangeData data,
                                                      final User user) {
        if (!data.confirmedOldPasswordMatched()) {
            throw new BusinessException("Confirmed old password not matched old password.");
        }

        if (data.oldPasswordMatchedNewPassword()) {
            throw new BusinessException("New password is the same as old password.");
        }

        if (!encoderService.isRawEqualHashed(
                data.getOldPassword(),
                user.getPasswordHash()
        )) {
            throw new BusinessException("Incorrect old password.");
        }
     }
}
