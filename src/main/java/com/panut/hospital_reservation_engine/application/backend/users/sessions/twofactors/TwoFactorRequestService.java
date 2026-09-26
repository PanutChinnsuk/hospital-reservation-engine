package com.panut.hospital_reservation_engine.application.backend.users.sessions.twofactors;

import com.panut.hospital_reservation_engine.application.SpringTransactionSynchronization;
import com.panut.hospital_reservation_engine.application.backend.mail.MailSenderService;
import com.panut.hospital_reservation_engine.application.backend.mail.body.MailData;
import com.panut.hospital_reservation_engine.application.backend.users.sessions.twofactors.code.TwoFactorCodeGenerator;
import com.panut.hospital_reservation_engine.application.backend.users.sessions.twofactors.code.service.TwoFactorCodeCreateService;
import com.panut.hospital_reservation_engine.application.backend.users.sessions.twofactors.session.service.TwoFactorSessionCreateService;
import com.panut.hospital_reservation_engine.application.backend.users.sessions.twofactors.validator.TwoFactorRequestValidator;
import com.panut.hospital_reservation_engine.application.backend.users.user.query.UserFinder;
import com.panut.hospital_reservation_engine.application.encoder.EncoderService;
import com.panut.hospital_reservation_engine.core.model.infolist.twofactor.TwoFactorTypeEnum;
import com.panut.hospital_reservation_engine.infrastructure.annotation.clarity.OverloadHelper;
import com.panut.hospital_reservation_engine.infrastructure.model.TwoFactorCode;
import com.panut.hospital_reservation_engine.infrastructure.model.User;
import com.panut.hospital_reservation_engine.infrastructure.model.sharedmodel.TwoFactorSession;
import com.panut.hospital_reservation_engine.infrastructure.security.jwt.JwtTokenBuilder;
import com.panut.hospital_reservation_engine.infrastructure.security.jwt.claims.JwtClaims;
import io.jsonwebtoken.Claims;
import jakarta.annotation.Nullable;
import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.UUID;


@Service
public class TwoFactorRequestService {
    private final TwoFactorCodeGenerator twoFactorCodeGenerator;
    private final TwoFactorCodeCreateService twoFactorCodeCreateService;
    private final TwoFactorSessionCreateService twoFactorSessionCreateService;
    private final JwtTokenBuilder jwtTokenBuilder;
    private final MailSenderService mailSenderService;
    private final EncoderService encoderService;
    private final TwoFactorRequestValidator twoFactorRequestValidator;
    private final UserFinder userFinder;
    private final JwtClaims jwtClaims;


    public TwoFactorRequestService(TwoFactorCodeGenerator twoFactorCodeGenerator,
                                   TwoFactorCodeCreateService twoFactorCodeCreateService,
                                   TwoFactorSessionCreateService twoFactorSessionCreateService,
                                   JwtTokenBuilder jwtTokenBuilder,
                                   MailSenderService mailSenderService,
                                   EncoderService encoderService,
                                   TwoFactorRequestValidator twoFactorRequestValidator,
                                   UserFinder userFinder,
                                   JwtClaims jwtClaims) {
        this.twoFactorCodeGenerator = twoFactorCodeGenerator;
        this.twoFactorCodeCreateService = twoFactorCodeCreateService;
        this.twoFactorSessionCreateService = twoFactorSessionCreateService;
        this.jwtTokenBuilder = jwtTokenBuilder;
        this.mailSenderService = mailSenderService;
        this.encoderService = encoderService;
        this.twoFactorRequestValidator = twoFactorRequestValidator;
        this.userFinder = userFinder;
        this.jwtClaims = jwtClaims;
    }

    private void sendEmail(final User user,
                           final TwoFactorTypeEnum twoFactorTypeEnum,
                           final String message) {
        String email = user.getUserEmail().getEmail();

        MailData mailData = MailData.builder()
                .email(email)
                .twoFactorTypeEnum(twoFactorTypeEnum)
                .message(message)
                .build();

        SpringTransactionSynchronization.runAfterTransaction(
                () -> mailSenderService.send(mailData)
        );

    }

    private String toMessage(final TwoFactorTypeEnum twoFactorTypeEnum,
                           final String code) {
        String msg = switch (twoFactorTypeEnum) {
            case LOGIN_2FA -> "YOUR LOGIN 2-STEP VERIFICATION CODE: ";
            case PASSWORD_CHANGE -> "YOUR PASSWORD CHANGE 2-STEP VERIFICATION CODE: ";
            case EMAIL_VERIFICATION -> "YOUR EMAIL VERIFICATION CODE: ";
            case RECOVERY_PASSWORD_CHANGE ->
                    "YOUR RECOVERY PASSWORD CHANGE 2-STEP VERIFICATION CODE: ";
            default -> "VERIFICATION CODE: ";
        };

        return msg + code;
    }

    @OverloadHelper
    private Map<String, String> request(final User user,
                                        final String clientAddress,
                                        final TwoFactorTypeEnum twoFactorTypeEnum,
                                        @Nullable final UUID userSessionJwtIndividualKey) {
        UUID usedJwtIndividualKey = userSessionJwtIndividualKey == null
                ? UUID.randomUUID()
                : userSessionJwtIndividualKey;

        String code = twoFactorCodeGenerator.getRandomCode();
        String hashed = encoderService.toHashed(code);



        TwoFactorCode twoFactorCode = twoFactorCodeCreateService
                .createCode(hashed,
                        twoFactorTypeEnum);

        TwoFactorSession twoFactorSession = twoFactorSessionCreateService
                .createSession(twoFactorCode, user, clientAddress,
                        usedJwtIndividualKey);

        String jwt = jwtTokenBuilder.generateTwoFactorToken(twoFactorSession);
        sendEmail(user, twoFactorTypeEnum, toMessage(twoFactorTypeEnum, code));

        return Map.of("twoFactorToken", jwt);

    }

    public Map<String, String> requestTwoFactorSession(final User user,
                                                       final String clientAddress,
                                                       final TwoFactorTypeEnum twoFactorTypeEnum) {
        return request(user, clientAddress, twoFactorTypeEnum, null);

    }

    public Map<String, String> requestTwoFactorSession(final User user,
                                                       final String clientAddress,
                                                       final TwoFactorTypeEnum twoFactorTypeEnum,
                                                       final UUID userSessionJwtIndividualKey) {
        return request(user, clientAddress, twoFactorTypeEnum, userSessionJwtIndividualKey);

    }



    public Map<String,String> requestConfirmVerification(final UUID userId,
                                                         final String clientAddress,
                                                         final TwoFactorTypeEnum fromRequest,
                                                         final String userSessionToken) {
        twoFactorRequestValidator.validateIsConfirmVerificationType(fromRequest);
        User user = userFinder.findForTwoFactor(userId);

        Claims validated = jwtClaims.getValidatedToken(userSessionToken);
        UUID userSessionJwtIndividualKey = JwtClaims.getIndividualKeyAsUUID(validated);

        return requestTwoFactorSession(user, clientAddress, fromRequest, userSessionJwtIndividualKey);
    }
}
