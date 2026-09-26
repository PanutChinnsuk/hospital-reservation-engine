package com.panut.hospital_reservation_engine.application.backend.authentication.service.why;

import com.panut.hospital_reservation_engine.api.data.authentication.TwoFactorRequest;
import com.panut.hospital_reservation_engine.api.data.authentication.TwoFactorVerificationData;
import com.panut.hospital_reservation_engine.api.data.users.credentials.PasswordChangeData;
import com.panut.hospital_reservation_engine.api.response.DataResult;
import com.panut.hospital_reservation_engine.application.CurrentUser;
import com.panut.hospital_reservation_engine.application.backend.users.recoverycode.service.UserOneTimeRecoveryCodeService;
import com.panut.hospital_reservation_engine.application.backend.users.sessions.twofactors.TwoFactorRequestService;
import com.panut.hospital_reservation_engine.application.backend.users.sessions.twofactors.session.service.TwoFactorVerificationService;
import com.panut.hospital_reservation_engine.application.backend.users.user.email.impl.UserEmailVerificationServiceImpl;
import com.panut.hospital_reservation_engine.application.backend.users.user.impl.UserCredentialServiceImpl;
import com.panut.hospital_reservation_engine.core.model.infolist.twofactor.TwoFactorTypeEnum;
import com.panut.hospital_reservation_engine.infrastructure.model.GrantedVerifiedAction;
import com.panut.hospital_reservation_engine.infrastructure.security.jwt.JwtTokenHeader;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Map;
import java.util.UUID;

@Service
@Transactional
public class TFT_Auth {
    private final TwoFactorRequestService twoFactorRequestService;
    private final TwoFactorVerificationService twoFactorVerificationService;
    private final UserEmailVerificationServiceImpl userEmailVerificationService;
    private final UserCredentialServiceImpl userCredentialService;
    private final UserOneTimeRecoveryCodeService userOneTimeRecoveryCodeService;

    public TFT_Auth(TwoFactorRequestService twoFactorRequestService,
                    TwoFactorVerificationService twoFactorVerificationService,
                    UserEmailVerificationServiceImpl userEmailVerificationService,
                    UserCredentialServiceImpl userCredentialService,
                    UserOneTimeRecoveryCodeService userOneTimeRecoveryCodeService) {
        this.twoFactorRequestService = twoFactorRequestService;
        this.twoFactorVerificationService = twoFactorVerificationService;
        this.userEmailVerificationService = userEmailVerificationService;
        this.userCredentialService = userCredentialService;
        this.userOneTimeRecoveryCodeService = userOneTimeRecoveryCodeService;
    }


    public DataResult<Map<String,String>> request(final TwoFactorRequest request,
                                   String clientAddress,
                                                  String userSessionToken) {
        UUID userId = CurrentUser.getCurrentUserId(null);


        return new DataResult<>(twoFactorRequestService.requestConfirmVerification(userId,
                clientAddress, request.getRequestedTwoFactorType(), userSessionToken),
                "requested tft");



    }



    public DataResult changePassword(PasswordChangeData data,
                                                         String twoFactorToken) {

        userCredentialService
                .updateCredentialPassword(null, twoFactorToken, data);


        return DataResult.defaultValue("Changed user password.");
    }


    public DataResult changeRevPassword(PasswordChangeData data,
                                     String twoFactorToken) {

        userCredentialService
                .updateRecoveryPassword(null, twoFactorToken, data);


        return DataResult.defaultValue("Changed user password.");
    }


    public DataResult getRecoveryGrant(TwoFactorVerificationData data,
                               String userSessionJwt) {
        GrantedVerifiedAction action = twoFactorVerificationService
                .verifyAndGrant(data, TwoFactorTypeEnum.RECOVERY_PASSWORD_CHANGE,
                        userSessionJwt);

        return DataResult.defaultValue("grant action");
    }

    public DataResult getGrant(TwoFactorVerificationData data,
                               String userSessionJwt) {
        GrantedVerifiedAction action = twoFactorVerificationService
                .verifyAndGrant(data, TwoFactorTypeEnum.PASSWORD_CHANGE,
                        userSessionJwt);

        return DataResult.defaultValue("grant action");
    }

    public DataResult verifyEmail(TwoFactorVerificationData data,
                                  String userSessionJwt) {

        userEmailVerificationService.verifyUserEmail(data,
                userSessionJwt);


        return DataResult.defaultValue("grant action");



    }


    public DataResult otpRevCode() {
        userOneTimeRecoveryCodeService
                .createCode(null);



        return DataResult.defaultValue("create otpRevCode.");
    }


}
