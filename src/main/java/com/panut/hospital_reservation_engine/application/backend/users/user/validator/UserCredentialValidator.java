package com.panut.hospital_reservation_engine.application.backend.users.user.validator;

import com.panut.hospital_reservation_engine.api.data.users.credentials.PasswordChangeData;
import com.panut.hospital_reservation_engine.application.encoder.EncoderService;
import com.panut.hospital_reservation_engine.core.model.infolist.twofactor.TwoFactorTypeEnum;
import com.panut.hospital_reservation_engine.infrastructure.annotation.clarity.OverloadHelper;
import com.panut.hospital_reservation_engine.infrastructure.exception.BusinessException;
import com.panut.hospital_reservation_engine.infrastructure.model.User;
import org.springframework.stereotype.Component;

@Component
public class UserCredentialValidator {
    private final EncoderService encoderService;

    public UserCredentialValidator(EncoderService encoderService) {
        this.encoderService = encoderService;
    }

    @OverloadHelper
    private void validate(final PasswordChangeData data,
                          final String oldPasswordHash) {
        if (!data.confirmedOldPasswordMatched()) {
            throw new BusinessException("Confirmed old password not matched old password.");
        }

        if (data.oldPasswordMatchedNewPassword()) {
            throw new BusinessException("New password is the same as old password.");
        }

        if (!encoderService.isRawEqualHashed(
                data.getOldPassword(),
                oldPasswordHash
        )) {
            throw new BusinessException("Incorrect old password.");
        }
    }

    public void validateNewCredentialPassword(final PasswordChangeData data,
                                                      final User user) {
        validate(data, user.getPasswordHash());
     }

    public void validateNewRecoveryPassword(final PasswordChangeData data,
                                                      final User user) {
        validate(data, user.getRecoveryPasswordHash());
    }
}
