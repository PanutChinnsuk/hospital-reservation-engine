package com.panut.hospital_reservation_engine.application.backend.users.sessions.twofactors.code;

import com.panut.hospital_reservation_engine.application.encoder.EncoderService;
import com.panut.hospital_reservation_engine.infrastructure.annotation.clarity.OverloadHelper;
import org.springframework.stereotype.Component;

import java.security.SecureRandom;

@Component
public class TwoFactorCodeGenerator {
    private final SecureRandom secureRandom;
    private final EncoderService encoderService;

    public TwoFactorCodeGenerator(SecureRandom secureRandom,
                                  EncoderService encoderService) {
        this.secureRandom = secureRandom;
        this.encoderService = encoderService;
    }

    private final Long ORIGIN = 100_000L;
    private final Long BOUND = 999_999L;

    @OverloadHelper
    private String random() {
        long rand = secureRandom.nextLong(ORIGIN, BOUND);

        return String.valueOf(rand);
    }


    public String getRandomCode() {
        return random();
    }

    public String getHashedRandomCode() {
        return encoderService.toHashed(random());
    }
}
