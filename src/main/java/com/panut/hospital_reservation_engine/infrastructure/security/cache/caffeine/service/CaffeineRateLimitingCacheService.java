package com.panut.hospital_reservation_engine.infrastructure.security.cache.caffeine.service;

import com.github.benmanes.caffeine.cache.Cache;
import com.panut.hospital_reservation_engine.core.cache.RateLimitingKeyIdentifier;
import com.panut.hospital_reservation_engine.infrastructure.annotation.clarity.OverloadHelper;
import com.panut.hospital_reservation_engine.infrastructure.security.cache.property.RateLimitingCacheKeyPrefixes;
import io.github.bucket4j.Bucket;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Slf4j
@Component
public class CaffeineRateLimitingCacheService {
    private final Cache<String, Bucket> rateLimitCache;
    private final RateLimitingCacheKeyPrefixes rateLimitingCacheKeyPrefixes;


    public CaffeineRateLimitingCacheService(@Qualifier("rateLimitCache")
                                            Cache<String, Bucket> rateLimitCache,
                                            RateLimitingCacheKeyPrefixes rateLimitingCacheKeyPrefixes) {
        this.rateLimitCache = rateLimitCache;
        this.rateLimitingCacheKeyPrefixes = rateLimitingCacheKeyPrefixes;
    }



    @OverloadHelper
    private Bucket storeAndGet(String key, Bucket bucket,
                               RateLimitingKeyIdentifier identifier) {
        log.info("Store bucket of key: " + key);

        rateLimitCache.put(key, bucket);

        Bucket afterPut = get(key, identifier);
        log.info("Result after put bucket of key: " + key);

        if (afterPut == null) throw new IllegalStateException("Bucket not found" +
                " by getting from caffeine rate limiting cache after put.");

        return afterPut;
    }


    public Bucket get(UUID userId,
                      RateLimitingKeyIdentifier identifier) {
        String key = rateLimitingCacheKeyPrefixes.toKey(userId, identifier);

        return rateLimitCache.getIfPresent(key);
    }

    public Bucket get(String clientAddress,
                      RateLimitingKeyIdentifier identifier) {
        String key = rateLimitingCacheKeyPrefixes.toKey(clientAddress,
                identifier);


        return rateLimitCache.getIfPresent(key);
    }


    public Bucket put(UUID userId, Bucket bucket,
                      RateLimitingKeyIdentifier identifier) {
        String key = rateLimitingCacheKeyPrefixes.toKey(userId, identifier);
        return storeAndGet(key, bucket, identifier);
    }

    public Bucket put(String any, Bucket bucket,
                      RateLimitingKeyIdentifier identifier) {
        String key = rateLimitingCacheKeyPrefixes.toKey(any, identifier);
        return storeAndGet(key, bucket, identifier);
    }


}
