package com.panut.hospital_reservation_engine.infrastructure.security.ratelimiting;

import com.panut.hospital_reservation_engine.core.cache.RateLimitingKeyIdentifier;
import com.panut.hospital_reservation_engine.infrastructure.exception.RateLimitExceeded;
import io.github.bucket4j.Bucket;
import io.github.bucket4j.BucketConfiguration;
import io.github.bucket4j.redis.lettuce.cas.LettuceBasedProxyManager;
import io.lettuce.core.RedisException;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;
import org.apache.catalina.DistributedManager;

import java.util.UUID;
import java.util.function.Supplier;


public final class BucketTryConsume {


    public static void consume(Bucket bucket) {
        if (!bucket.tryConsume(1L)) {
            throw new RateLimitExceeded("Rate limit exceeded.");
        }
    }

    public static void consume(Supplier<Bucket> oldBucket,
                        Supplier<Bucket> newBucket) {

        Bucket bucket = oldBucket.get();

        if (bucket == null) {
            bucket = newBucket.get();
        }

        BucketTryConsume.consume(bucket);
    }

    public static void consume(LettuceBasedProxyManager distributedProxyManager,
                          Supplier<Bucket> build) throws RedisException {
        Bucket bucket = build.get();

        BucketTryConsume.consume(bucket);
    }
}
