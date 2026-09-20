package com.panut.hospital_reservation_engine.infrastructure.security.cache.property;

import com.panut.hospital_reservation_engine.core.cache.RateLimitingKeyIdentifier;
import com.panut.hospital_reservation_engine.infrastructure.security.cache.CacheKeys;
import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
@ConfigurationProperties(prefix = "cache.ratelimiting.keyprefixes")
@Data
public class RateLimitingCacheKeyPrefixes {
    private String rateLimitingPrefix;
    private String apiRateLimitingPrefix;
    private String authRateLimitingPrefix;
    private String sessionRefreshRateLimitingPrefix;
    private String twoFactorRateLimitingPrefix;



    private String getFromIdentifer(RateLimitingKeyIdentifier identifier) {
        return switch (identifier) {
            case API -> apiRateLimitingPrefix;
            case AUTH -> authRateLimitingPrefix;
            case TWO_FACTOR -> twoFactorRateLimitingPrefix;
            case SESSION_REFRESH -> sessionRefreshRateLimitingPrefix;
            case null, default -> rateLimitingPrefix;
        };
    }

    public String toKey(UUID userId, RateLimitingKeyIdentifier identifier) {
        return CacheKeys.getKey(userId,
                getFromIdentifer(identifier));
    }


    public String toKey(String any, RateLimitingKeyIdentifier identifier) {
        return CacheKeys.getKey(any,
                getFromIdentifer(identifier));
    }
}
