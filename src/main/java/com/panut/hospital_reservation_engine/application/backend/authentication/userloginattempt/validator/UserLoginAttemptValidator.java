package com.panut.hospital_reservation_engine.application.backend.authentication.userloginattempt.validator;

import com.panut.hospital_reservation_engine.application.backend.authentication.userloginattempt.query.UserLoginAttemptFinder;
import com.panut.hospital_reservation_engine.application.property.AuthenticationProperty;
import com.panut.hospital_reservation_engine.infrastructure.exception.AuthenticationAttemptsExceeded;
import com.panut.hospital_reservation_engine.infrastructure.model.User;
import org.springframework.stereotype.Component;

@Component
public class UserLoginAttemptValidator {
    private final UserLoginAttemptFinder userLoginAttemptFinder;
    private final AuthenticationProperty authenticationProperty;

    public UserLoginAttemptValidator(UserLoginAttemptFinder userLoginAttemptFinder,
                                     AuthenticationProperty authenticationProperty) {
        this.userLoginAttemptFinder = userLoginAttemptFinder;
        this.authenticationProperty = authenticationProperty;
    }


    public void validateExceededAttempts(final User user,
                                         final String clientAddress) {
        if (userLoginAttemptFinder.getUserLoginAttempts(user, clientAddress).
        size() >= authenticationProperty.getMaxAttempts()) {
            throw new AuthenticationAttemptsExceeded("Exceeded maximum login attempts.");
        }
    }
}
