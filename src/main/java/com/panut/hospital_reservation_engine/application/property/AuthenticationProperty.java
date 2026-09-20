package com.panut.hospital_reservation_engine.application.property;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.security.core.parameters.P;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;

@Component
@ConfigurationProperties(prefix = "system.authentication")
@Data
public class AuthenticationProperty {
    private int maxAttempts;
    private int attemptThresholdMinutes;

    public LocalDateTime getThresholdTimeForAttempts() {
        return LocalDateTime.now().minus(attemptThresholdMinutes, ChronoUnit.MINUTES);
    }
}
