package com.panut.hospital_reservation_engine.application.property;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;

@Component
@ConfigurationProperties(prefix = "system.authentication.grantedverifiedactions")
@Data
public class GrantedVerifiedActionProperty {
    private int lifeTimeSeconds;


    public LocalDateTime getExpiry() {
        return LocalDateTime.now().plus(lifeTimeSeconds, ChronoUnit.SECONDS);
    }
}
