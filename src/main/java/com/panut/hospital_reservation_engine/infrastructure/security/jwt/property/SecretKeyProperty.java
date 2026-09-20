package com.panut.hospital_reservation_engine.infrastructure.security.jwt.property;

import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Component
@ConfigurationProperties(prefix = "system")
@Data
public class SecretKeyProperty {
    private String apiKey;



}
