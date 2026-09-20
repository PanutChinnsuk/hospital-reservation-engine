package com.panut.hospital_reservation_engine.infrastructure.security.ratelimiting;

import com.panut.hospital_reservation_engine.infrastructure.security.ratelimiting.config.Bucket4JConfig;
import io.github.bucket4j.Bucket;
import org.springframework.stereotype.Component;

@Component
public class BucketBuilder {
    private final Bucket4JConfig bucket4JConfig;

    public BucketBuilder(Bucket4JConfig bucket4JConfig) {
        this.bucket4JConfig = bucket4JConfig;
    }


    public Bucket apiBucket() {
        return Bucket.builder()
                .addLimit(bucket4JConfig.getApi())
                .build();
    }

    public Bucket authBucket() {
        return Bucket.builder()
                .addLimit(bucket4JConfig.getAuth())
                .build();
    }

    public Bucket twoFactorBucket() {
        return Bucket.builder()
                .addLimit(bucket4JConfig.getTwoFactor())
                .build();
    }

    public Bucket sessionRefreshBucket() {
        return Bucket.builder()
                .addLimit(bucket4JConfig.getSessionRefresh())
                .build();
    }

}
