package com.panut.hospital_reservation_engine.infrastructure.property;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Component
@ConfigurationProperties(prefix = "system.time")
@Data
public class SystemTimeProperty {
    private String systemZoneOffset;
}
