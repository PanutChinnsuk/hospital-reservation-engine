package com.panut.hospital_reservation_engine.application.encoder;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class EncoderService {
    private final PasswordEncoder passwordEncoder;

    public EncoderService(PasswordEncoder passwordEncoder) {
        this.passwordEncoder = passwordEncoder;
    }


    public String toHashed(final String any) {
        return passwordEncoder.encode(any);
    }

    public boolean isRawEqualHashed(final String raw,
                                    final String hashed) {
        return passwordEncoder.matches(raw, hashed);
    }
}
