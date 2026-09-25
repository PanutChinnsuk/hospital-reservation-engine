package com.panut.hospital_reservation_engine.application.backend.users.recoverycode.service;

import com.panut.hospital_reservation_engine.api.data.authentication.UserOneTimeRecoveryCodeData;
import com.panut.hospital_reservation_engine.infrastructure.aop.anno.param.AutofillUserIdIfNull;

import java.util.UUID;

public interface UserOneTimeRecoveryCodeService {
    void consume(@AutofillUserIdIfNull UUID userId,
            final UserOneTimeRecoveryCodeData data);
}
