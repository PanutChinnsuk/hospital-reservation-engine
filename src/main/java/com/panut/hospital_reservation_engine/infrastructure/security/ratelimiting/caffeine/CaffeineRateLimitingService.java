package com.panut.hospital_reservation_engine.infrastructure.security.ratelimiting.caffeine;

import com.panut.hospital_reservation_engine.application.CurrentUser;
import com.panut.hospital_reservation_engine.core.cache.RateLimitingKeyIdentifier;
import com.panut.hospital_reservation_engine.infrastructure.security.cache.caffeine.service.CaffeineRateLimitingCacheService;
import com.panut.hospital_reservation_engine.infrastructure.security.ratelimiting.BucketBuilder;
import com.panut.hospital_reservation_engine.infrastructure.security.ratelimiting.BucketTryConsume;
import io.github.bucket4j.Bucket;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class CaffeineRateLimitingService {
    private final CaffeineRateLimitingCacheService caffeineRateLimitingCacheService;


    public CaffeineRateLimitingService(CaffeineRateLimitingCacheService caffeineRateLimitingCacheService) {
        this.caffeineRateLimitingCacheService = caffeineRateLimitingCacheService;
    }



    public void rateLimit(UUID anyId,
                          RateLimitingKeyIdentifier identifier,
                          Bucket blueprintBucket) {
        UUID keyId = anyId == null
                ? CurrentUser.getCurrentUser().getUserId()
                : anyId;


        BucketTryConsume.consume(() -> caffeineRateLimitingCacheService.get(keyId,
                        identifier),
                () -> caffeineRateLimitingCacheService.put(keyId,
                        blueprintBucket, identifier));
    }

    public void rateLimit(String any,
                          RateLimitingKeyIdentifier identifier,
                          Bucket blueprintBucket) {
        BucketTryConsume.consume(() -> caffeineRateLimitingCacheService.get(any,
                        identifier),
                () -> caffeineRateLimitingCacheService.put(any,
                        blueprintBucket, identifier));
    }


}
