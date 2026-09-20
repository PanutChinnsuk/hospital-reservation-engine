package com.panut.hospital_reservation_engine.application.property;

import com.panut.hospital_reservation_engine.infrastructure.model.sharedmodel.UserSession;
import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;

@Component
@ConfigurationProperties(prefix = "system.authentication.users.usersession")
@Data
public class UserSessionProperty {
    private int lifeTimeMinutes;
    private int pendingDeleteCachedUserSessionLifeTimeDays;
    private int batchRevokeLimit;
    private int refreshThresholdMinutes;


    public LocalDateTime getExpiry() {
        return LocalDateTime.now().plus(lifeTimeMinutes, ChronoUnit.MINUTES);
    }

    public LocalDateTime getPendingDeleteCachedUserSessionExpiry() {
        return LocalDateTime.now().plus(pendingDeleteCachedUserSessionLifeTimeDays,
                ChronoUnit.DAYS);
    }


}
