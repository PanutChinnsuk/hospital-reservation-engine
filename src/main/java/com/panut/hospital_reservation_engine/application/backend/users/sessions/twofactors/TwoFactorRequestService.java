package com.panut.hospital_reservation_engine.application.backend.users.sessions.twofactors;

import com.panut.hospital_reservation_engine.application.SpringTransactionSynchronization;
import com.panut.hospital_reservation_engine.application.backend.mail.MailSenderService;
import com.panut.hospital_reservation_engine.application.backend.mail.body.MailData;
import com.panut.hospital_reservation_engine.application.backend.users.sessions.twofactors.code.TwoFactorCodeGenerator;
import com.panut.hospital_reservation_engine.application.backend.users.sessions.twofactors.code.service.TwoFactorCodeCreateService;
import com.panut.hospital_reservation_engine.application.backend.users.sessions.twofactors.session.service.TwoFactorSessionCreateService;
import com.panut.hospital_reservation_engine.application.encoder.EncoderService;
import com.panut.hospital_reservation_engine.core.model.infolist.twofactor.TwoFactorTypeEnum;
import com.panut.hospital_reservation_engine.infrastructure.model.TwoFactorCode;
import com.panut.hospital_reservation_engine.infrastructure.model.User;
import com.panut.hospital_reservation_engine.infrastructure.model.sharedmodel.TwoFactorSession;
import com.panut.hospital_reservation_engine.infrastructure.security.jwt.JwtTokenBuilder;
import org.springframework.stereotype.Service;

import java.util.Map;

enum MessageType {
    LOGIN_2FA,
    PASSWORD_CHANGE
}

@Service
public class TwoFactorRequestService {
    private final TwoFactorCodeGenerator twoFactorCodeGenerator;
    private final TwoFactorCodeCreateService twoFactorCodeCreateService;
    private final TwoFactorSessionCreateService twoFactorSessionCreateService;
    private final JwtTokenBuilder jwtTokenBuilder;
    private final MailSenderService mailSenderService;
    private final EncoderService encoderService;


    public TwoFactorRequestService(TwoFactorCodeGenerator twoFactorCodeGenerator,
                                   TwoFactorCodeCreateService twoFactorCodeCreateService,
                                   TwoFactorSessionCreateService twoFactorSessionCreateService,
                                   JwtTokenBuilder jwtTokenBuilder,
                                   MailSenderService mailSenderService,
                                   EncoderService encoderService) {
        this.twoFactorCodeGenerator = twoFactorCodeGenerator;
        this.twoFactorCodeCreateService = twoFactorCodeCreateService;
        this.twoFactorSessionCreateService = twoFactorSessionCreateService;
        this.jwtTokenBuilder = jwtTokenBuilder;
        this.mailSenderService = mailSenderService;
        this.encoderService = encoderService;
    }

    private void sendEmail(final User user,
                           final TwoFactorTypeEnum twoFactorTypeEnum,
                           final String message) {
        MailData mailData = MailData.builder()
                .email(user.getEmail())
                .twoFactorTypeEnum(twoFactorTypeEnum)
                .message(message)
                .build();

        SpringTransactionSynchronization.runAfterTransaction(
                () -> mailSenderService.send(mailData)
        );

    }

    private String toMessage(final MessageType messageType,
                           final String code) {
        String msg = switch (messageType) {
            case LOGIN_2FA -> "YOUR LOGIN 2-STEP VERIFICATION PASSWORD: ";
            case PASSWORD_CHANGE -> "YOUR PASSWORD CHANGE 2-STEP VERIFICATION PASSWORD: ";
        };

        return msg + code;
    }

    public Map<String, String> requestTwoFactorSession(final User user,
                                                       final String clientAddress,
                                                       final TwoFactorTypeEnum twoFactorTypeEnum) {
        String code = twoFactorCodeGenerator.getRandomCode();
        String hashed = encoderService.toHashed(code);

        TwoFactorCode twoFactorCode = twoFactorCodeCreateService
                .createCode(hashed,
                        twoFactorTypeEnum);

        TwoFactorSession twoFactorSession = twoFactorSessionCreateService
                .createSession(twoFactorCode, user, clientAddress);

        String jwt = jwtTokenBuilder.generateTwoFactorToken(twoFactorSession);
        sendEmail(user, twoFactorTypeEnum, toMessage(MessageType.LOGIN_2FA, code));

        return Map.of("twoFactorToken", jwt);

    }
}
