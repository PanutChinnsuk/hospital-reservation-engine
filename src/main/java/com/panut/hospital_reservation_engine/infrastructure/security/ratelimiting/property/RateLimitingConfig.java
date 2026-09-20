package com.panut.hospital_reservation_engine.infrastructure.security.ratelimiting.property;

public interface RateLimitingConfig {
    int getMaxPerUser();
    int getRefillSeconds();
}
