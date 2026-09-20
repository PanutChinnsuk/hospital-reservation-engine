package com.panut.hospital_reservation_engine.application.backend.authentication.userloginattempt.query;

import com.panut.hospital_reservation_engine.application.encoder.EncoderService;
import com.panut.hospital_reservation_engine.application.property.AuthenticationProperty;
import com.panut.hospital_reservation_engine.infrastructure.model.User;
import com.panut.hospital_reservation_engine.infrastructure.model.UserLoginAttempt;
import com.panut.hospital_reservation_engine.infrastructure.repository.UserLoginAttemptRepository;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class UserLoginAttemptFinder {
    private final UserLoginAttemptRepository userLoginAttemptRepository;
    private final AuthenticationProperty authenticationProperty;
    private final EncoderService encoderService;

    public UserLoginAttemptFinder(UserLoginAttemptRepository userLoginAttemptRepository,
                                  AuthenticationProperty authenticationProperty,
                                  EncoderService encoderService) {
        this.userLoginAttemptRepository = userLoginAttemptRepository;
        this.authenticationProperty = authenticationProperty;
        this.encoderService = encoderService;
    }

    public List<UserLoginAttempt> getUserLoginAttempts(final User user,
                                                       final String clientAddress) {
        return userLoginAttemptRepository
                .getUserLoginAttempts(user.getUserId(),
                        authenticationProperty.getThresholdTimeForAttempts(),
                        PageRequest.of(0, authenticationProperty.getMaxAttempts()),
                        clientAddress);
    }
}
