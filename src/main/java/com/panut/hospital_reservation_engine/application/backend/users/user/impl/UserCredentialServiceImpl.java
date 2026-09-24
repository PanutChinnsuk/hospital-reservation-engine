package com.panut.hospital_reservation_engine.application.backend.users.user.impl;

import com.panut.hospital_reservation_engine.api.data.users.credentials.PasswordChangeData;
import com.panut.hospital_reservation_engine.application.CurrentUser;
import com.panut.hospital_reservation_engine.application.backend.users.sessions.twofactors.grantedaction.service.GrantedVerifiedActionService;
import com.panut.hospital_reservation_engine.application.backend.users.user.query.UserFinder;
import com.panut.hospital_reservation_engine.application.backend.users.user.validator.UserCredentialValidator;
import com.panut.hospital_reservation_engine.application.encoder.EncoderService;
import com.panut.hospital_reservation_engine.core.model.infolist.twofactor.TwoFactorTypeEnum;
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


    public UserCredentialServiceImpl(UserFinder userFinder,
                                     EncoderService encoderService,
                                     UserCredentialValidator userCredentialValidator,
                                     GrantedVerifiedActionService grantedVerifiedActionService) {
        this.userFinder = userFinder;
        this.encoderService = encoderService;
        this.userCredentialValidator = userCredentialValidator;
        this.grantedVerifiedActionService = grantedVerifiedActionService;
    }




    public User updatePassword(@Nullable UUID userId,
                               String twoFactorToken,
                               final PasswordChangeData data) {
        userCredentialValidator.validateNewPasswordMatchedOldPassword(data);

        User user = grantedVerifiedActionService.consumeIfUserHasVerifiedEmail(userId,
                TwoFactorTypeEnum.PASSWORD_CHANGE, twoFactorToken);

        log.info("User changed password.");
        user.changePassword(encoderService.toHashed(data.getNewPassword()));

        return user;
    }







}
