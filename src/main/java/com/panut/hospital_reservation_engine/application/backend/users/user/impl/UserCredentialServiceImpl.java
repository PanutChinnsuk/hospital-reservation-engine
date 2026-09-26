package com.panut.hospital_reservation_engine.application.backend.users.user.impl;

import com.panut.hospital_reservation_engine.api.data.users.credentials.PasswordChangeData;
import com.panut.hospital_reservation_engine.application.CurrentUser;
import com.panut.hospital_reservation_engine.application.backend.users.sessions.twofactors.grantedaction.service.GrantedVerifiedActionService;
import com.panut.hospital_reservation_engine.application.backend.users.user.UserEntityManager;
import com.panut.hospital_reservation_engine.application.backend.users.user.query.UserFinder;
import com.panut.hospital_reservation_engine.application.backend.users.user.validator.UserCredentialValidator;
import com.panut.hospital_reservation_engine.application.encoder.EncoderService;
import com.panut.hospital_reservation_engine.core.model.infolist.twofactor.TwoFactorTypeEnum;
import com.panut.hospital_reservation_engine.infrastructure.annotation.clarity.OverloadHelper;
import com.panut.hospital_reservation_engine.infrastructure.aop.anno.UseCurrentUserIdIfProvidedUserIdIsNull;
import com.panut.hospital_reservation_engine.infrastructure.aop.anno.param.AutofillUserIdIfNull;
import com.panut.hospital_reservation_engine.infrastructure.exception.BusinessException;
import com.panut.hospital_reservation_engine.infrastructure.model.User;
import jakarta.annotation.Nullable;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@Slf4j
public class UserCredentialServiceImpl {
    private final UserFinder userFinder;
    private final EncoderService encoderService;
    private final UserCredentialValidator userCredentialValidator;
    private final GrantedVerifiedActionService grantedVerifiedActionService;
    private final UserEntityManager userEntityManager;


    public UserCredentialServiceImpl(UserFinder userFinder,
                                     EncoderService encoderService,
                                     UserCredentialValidator userCredentialValidator,
                                     GrantedVerifiedActionService grantedVerifiedActionService,
                                     UserEntityManager userEntityManager) {
        this.userFinder = userFinder;
        this.encoderService = encoderService;
        this.userCredentialValidator = userCredentialValidator;
        this.grantedVerifiedActionService = grantedVerifiedActionService;
        this.userEntityManager = userEntityManager;
    }




    @OverloadHelper
    private User updatePassword(final UUID userId,
                                final String twoFactorToken,
                                final PasswordChangeData data,
                                final TwoFactorTypeEnum required) {
        User user = userFinder.findForTwoFactor(userId);


        if (required == TwoFactorTypeEnum.PASSWORD_CHANGE) userCredentialValidator
                .validateNewCredentialPassword(data, user);
        if (required == TwoFactorTypeEnum.RECOVERY_PASSWORD_CHANGE) userCredentialValidator
                .validateNewRecoveryPassword(data, user);

        log.info("User changed password.");
        user.changePassword(encoderService.toHashed(data.getNewPassword()));

        grantedVerifiedActionService.consumeIfUserHasVerifiedEmail(user,
                required, twoFactorToken);

        return user;
    }

    @UseCurrentUserIdIfProvidedUserIdIsNull
    public User updateCredentialPassword(@AutofillUserIdIfNull UUID userId,
                               final String twoFactorToken,
                               final PasswordChangeData data) {
      return updatePassword(userId, twoFactorToken, data,
              TwoFactorTypeEnum.PASSWORD_CHANGE);
    }

    @UseCurrentUserIdIfProvidedUserIdIsNull
    public User updateRecoveryPassword(@AutofillUserIdIfNull UUID userId,
                                         final String twoFactorToken,
                                         final PasswordChangeData data) {
        return updatePassword(userId, twoFactorToken, data,
                TwoFactorTypeEnum.RECOVERY_PASSWORD_CHANGE);
    }







}
