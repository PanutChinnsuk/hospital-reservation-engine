package com.panut.hospital_reservation_engine.application.backend.users.user.validator;

import com.panut.hospital_reservation_engine.api.data.users.credentials.PasswordChangeData;
import com.panut.hospital_reservation_engine.infrastructure.exception.BusinessException;
import org.springframework.stereotype.Component;

@Component
public class UserCredentialValidator {



    public void validateNewPasswordMatchedOldPassword(final PasswordChangeData data) {
        if (!data.confirmedOldPasswordMatched()) {
            throw new BusinessException("Confirmed old password not matched old password.");
        }

        if (data.oldPasswordMatchedNewPassword()) {
            throw new BusinessException("New password is the same as old password.");
        }
     }
}
