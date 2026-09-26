package com.panut.hospital_reservation_engine.application.backend.users.recoverycode.service;

import com.panut.hospital_reservation_engine.api.data.authentication.UserOneTimeRecoveryCodeData;
import com.panut.hospital_reservation_engine.infrastructure.aop.anno.param.AutofillUserIdIfNull;
import com.panut.hospital_reservation_engine.infrastructure.model.UserOneTimeRecoveryCode;

import java.util.UUID;

public interface UserOneTimeRecoveryCodeService {
    UserOneTimeRecoveryCode consume(@AutofillUserIdIfNull UUID userId,
            final UserOneTimeRecoveryCodeData data);

    UserOneTimeRecoveryCode createCode(@AutofillUserIdIfNull UUID userId);
}
