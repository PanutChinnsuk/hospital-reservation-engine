package com.panut.hospital_reservation_engine.application.backend.users.recoverycode.impl;

import com.panut.hospital_reservation_engine.api.data.authentication.UserOneTimeRecoveryCodeData;
import com.panut.hospital_reservation_engine.application.backend.users.recoverycode.query.UserOneTimeRecoveryCodeFinder;
import com.panut.hospital_reservation_engine.application.backend.users.recoverycode.service.UserOneTimeRecoveryCodeCreateService;
import com.panut.hospital_reservation_engine.application.backend.users.recoverycode.service.UserOneTimeRecoveryCodeService;
import com.panut.hospital_reservation_engine.application.backend.users.recoverycode.validator.UserOneTimeRecoveryCodeValidator;
import com.panut.hospital_reservation_engine.application.backend.users.user.query.UserFinder;
import com.panut.hospital_reservation_engine.infrastructure.aop.anno.UseCurrentUserIdIfProvidedUserIdIsNull;
import com.panut.hospital_reservation_engine.infrastructure.aop.anno.param.AutofillUserIdIfNull;
import com.panut.hospital_reservation_engine.infrastructure.model.User;
import com.panut.hospital_reservation_engine.infrastructure.model.UserOneTimeRecoveryCode;
import com.panut.hospital_reservation_engine.infrastructure.repository.UserOneTimeRecoveryCodeRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class UserOneTimeRecoveryCodeServiceImpl implements UserOneTimeRecoveryCodeService {
    private final UserOneTimeRecoveryCodeCreateService userOneTimeRecoveryCodeCreateService;
    private final UserOneTimeRecoveryCodeRepository userOneTimeRecoveryCodeRepository;
    private final UserFinder userFinder;
    private final UserOneTimeRecoveryCodeFinder userOneTimeRecoveryCodeFinder;
    private final UserOneTimeRecoveryCodeValidator userOneTimeRecoveryCodeValidator;

    public UserOneTimeRecoveryCodeServiceImpl(UserOneTimeRecoveryCodeCreateService userOneTimeRecoveryCodeCreateService,
                                              UserOneTimeRecoveryCodeRepository userOneTimeRecoveryCodeRepository,
                                              UserFinder userFinder,
                                              UserOneTimeRecoveryCodeFinder userOneTimeRecoveryCodeFinder,
                                              UserOneTimeRecoveryCodeValidator userOneTimeRecoveryCodeValidator) {
        this.userOneTimeRecoveryCodeCreateService = userOneTimeRecoveryCodeCreateService;
        this.userOneTimeRecoveryCodeRepository = userOneTimeRecoveryCodeRepository;
        this.userFinder = userFinder;
        this.userOneTimeRecoveryCodeFinder = userOneTimeRecoveryCodeFinder;
        this.userOneTimeRecoveryCodeValidator = userOneTimeRecoveryCodeValidator;
    }

    private void lockAllAndRevoke(final UUID userId) {
        List<Long> codeIds = userOneTimeRecoveryCodeRepository
                .findAllByUserId(userId);

        userOneTimeRecoveryCodeRepository.revokeAll(codeIds);
    }

    @Override
    @UseCurrentUserIdIfProvidedUserIdIsNull
    public UserOneTimeRecoveryCode createCode(@AutofillUserIdIfNull UUID userId) {
        lockAllAndRevoke(userId);

        UserOneTimeRecoveryCode code = userOneTimeRecoveryCodeCreateService
                .createUserOneTimeRecoveryCode(userId);


        return code;
    }


    @Override
    @UseCurrentUserIdIfProvidedUserIdIsNull
    public UserOneTimeRecoveryCode consume(@AutofillUserIdIfNull UUID userId,
                        final UserOneTimeRecoveryCodeData data) {
        User user = userFinder.findGenericUser(userId);

        UserOneTimeRecoveryCode code = userOneTimeRecoveryCodeFinder
                .getOneTimeRecoveryCode(user.getUserId());

        userOneTimeRecoveryCodeValidator.validateCode(user, data,
                code);

        code.revoked();

        return code;
    }
}
