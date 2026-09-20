package com.panut.hospital_reservation_engine.application.http;

import com.panut.hospital_reservation_engine.application.encoder.EncoderService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.stereotype.Component;

@Component
public class ServletRequestClientAddress {
    private final EncoderService encoderService;

    public ServletRequestClientAddress(EncoderService encoderService) {
        this.encoderService = encoderService;
    }

    private static String get(final HttpServletRequest r) {
        String unsplited = r.getHeader("X-Forwarded-For");

        if (unsplited != null && !unsplited.isBlank()) {
            String[] splits = unsplited.split(",");

            if (splits.length >= 2) {
                return splits[0];
            }
        }




        String remoteAddress = r.getRemoteAddr();
        String[] fromRemoteAddr = remoteAddress.split(",");
        return fromRemoteAddr.length > 1
                ? fromRemoteAddr[0]
                : remoteAddress;
    }

    public static String getRaw(final HttpServletRequest r) {
        return get(r);
    }

    public String getHashed(final HttpServletRequest r) {
        return encoderService.toHashed(get(r));
    }

}
