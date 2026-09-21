package com.panut.hospital_reservation_engine.infrastructure.security.ratelimiting.distributed;

import com.panut.hospital_reservation_engine.core.cache.RateLimitingKeyIdentifier;
import com.panut.hospital_reservation_engine.infrastructure.aop.anno.ReturnBooleanWhenRedisIsDown;
import com.panut.hospital_reservation_engine.infrastructure.security.cache.property.RateLimitingCacheKeyPrefixes;
import com.panut.hospital_reservation_engine.infrastructure.security.ratelimiting.BucketTryConsume;
import com.panut.hospital_reservation_engine.infrastructure.security.ratelimiting.DistributedBucketConfigurationBuilder;
import io.github.bucket4j.Bucket;
import io.github.bucket4j.BucketConfiguration;
import io.github.bucket4j.redis.lettuce.cas.LettuceBasedProxyManager;
import io.lettuce.core.RedisException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeansException;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;

import java.util.UUID;
import java.util.function.Supplier;

@Service
@Slf4j
public class DistributedRateLimitingService {
    private final LettuceBasedProxyManager<String> distributedProxyManager;
    private final RateLimitingCacheKeyPrefixes rateLimitingCacheKeyPrefixes;

    public DistributedRateLimitingService(@Qualifier("distributedProxyManager") @Lazy
                                          LettuceBasedProxyManager<String> distributedProxyManager,
                                          RateLimitingCacheKeyPrefixes rateLimitingCacheKeyPrefixes) {

        this.distributedProxyManager = distributedProxyManager;
        this.rateLimitingCacheKeyPrefixes = rateLimitingCacheKeyPrefixes;
    }


    @ReturnBooleanWhenRedisIsDown(false)
    public boolean rateLimit(UUID anyId,
                          RateLimitingKeyIdentifier identifier,
                          Supplier<BucketConfiguration> blueprintBucketConfiguration) {

        try {
            BucketTryConsume.consume(distributedProxyManager,
                    () -> distributedProxyManager.builder()
                            .build(rateLimitingCacheKeyPrefixes.toKey(anyId,
                                    identifier), blueprintBucketConfiguration));

            return true;
        }catch (RedisException | BeansException e) {
            log.error(e.getLocalizedMessage());
            return false;
        }

    }

    @ReturnBooleanWhenRedisIsDown(false)
    public boolean rateLimit(String any,
                          RateLimitingKeyIdentifier identifier,
                             Supplier<BucketConfiguration> blueprintBucketConfiguration) {

        try {
            BucketTryConsume.consume(distributedProxyManager,
                    () -> distributedProxyManager.builder()
                            .build(rateLimitingCacheKeyPrefixes.toKey(any,
                                    identifier), blueprintBucketConfiguration));

            return true;
        }catch (RedisException | BeansException e) {
            log.error(e.getLocalizedMessage());
            return false;
        }
    }
}
