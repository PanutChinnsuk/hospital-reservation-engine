package com.panut.hospital_reservation_engine.application.backend.users.user.service;

import com.panut.hospital_reservation_engine.api.data.users.registration.UserRegistrationData;
import com.panut.hospital_reservation_engine.infrastructure.model.User;
import com.panut.hospital_reservation_engine.infrastructure.model.UserEmail;

public interface UserCreateService {
    User createUser(final UserRegistrationData data,
                    final UserEmail userEmail);
}
