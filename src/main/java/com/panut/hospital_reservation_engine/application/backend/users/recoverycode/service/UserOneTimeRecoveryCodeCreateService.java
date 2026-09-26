package com.panut.hospital_reservation_engine.application.backend.users.recoverycode.service;

import com.panut.hospital_reservation_engine.application.CurrentUser;
import com.panut.hospital_reservation_engine.application.backend.users.recoverycode.UserOneTimeRecoveryCodeEntityManager;
import com.panut.hospital_reservation_engine.application.backend.users.recoverycode.UserOneTimeRecoveryCodeGenerator;
import com.panut.hospital_reservation_engine.application.backend.users.user.query.UserFinder;
import com.panut.hospital_reservation_engine.infrastructure.model.User;
import com.panut.hospital_reservation_engine.infrastructure.model.UserOneTimeRecoveryCode;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@Slf4j
public class UserOneTimeRecoveryCodeCreateService {
    private final UserOneTimeRecoveryCodeEntityManager userOneTimeRecoveryCodeEntityManager;
    private final UserOneTimeRecoveryCodeGenerator userOneTimeRecoveryCodeGenerator;
    private final UserFinder userFinder;

    public UserOneTimeRecoveryCodeCreateService(UserOneTimeRecoveryCodeEntityManager userOneTimeRecoveryCodeEntityManager,
                                                UserOneTimeRecoveryCodeGenerator userOneTimeRecoveryCodeGenerator,
                                                UserFinder userFinder) {
        this.userOneTimeRecoveryCodeEntityManager = userOneTimeRecoveryCodeEntityManager;
        this.userOneTimeRecoveryCodeGenerator = userOneTimeRecoveryCodeGenerator;
        this.userFinder = userFinder;
    }



    public UserOneTimeRecoveryCode createUserOneTimeRecoveryCode(UUID userId) {
        User user = userFinder.findGenericUser(userId);
        String code = userOneTimeRecoveryCodeGenerator.randomCode();

        UserOneTimeRecoveryCode userOneTimeRecoveryCode =
                userOneTimeRecoveryCodeEntityManager.save(
                UserOneTimeRecoveryCode.builder()
                        .code(code)
                        .user(user)
                        .build()
        );

        log.info("created user one time recovery code.");

        return userOneTimeRecoveryCode;
    }
}
