package com.panut.hospital_reservation_engine.infrastructure.security.filter;

import jakarta.servlet.http.HttpServletResponse;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;
import org.springframework.http.HttpStatus;

import java.io.IOException;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public final class FilterResponse {

    public static void writeResponse(HttpServletResponse response,
                               String msg) throws IOException {
        response
                .getWriter()
                .write("{\"error\":" + "\"" + msg + "\"}");

        response.setContentType("application/json");
        response.setStatus(HttpStatus.UNAUTHORIZED.value());
    }

}
