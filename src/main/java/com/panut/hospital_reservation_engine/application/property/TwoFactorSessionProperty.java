package com.panut.hospital_reservation_engine.application.property;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;

@Component
@ConfigurationProperties(prefix = "system.authentication.users.twofactorsession")
@Data
public class TwoFactorSessionProperty {
    private int lifeTimeMinutes;



    public LocalDateTime getExpiry() {
        return LocalDateTime.now().plus(lifeTimeMinutes, ChronoUnit.MINUTES);
    }



}
