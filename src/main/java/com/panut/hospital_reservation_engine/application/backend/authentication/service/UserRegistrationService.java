package com.panut.hospital_reservation_engine.application.backend.authentication.service;

import com.panut.hospital_reservation_engine.api.data.users.registration.UserRegistrationData;

import java.util.Map;

public interface UserRegistrationService {
    Map<String, String> register(final UserRegistrationData data,
                                 final String clientAddress);
}
