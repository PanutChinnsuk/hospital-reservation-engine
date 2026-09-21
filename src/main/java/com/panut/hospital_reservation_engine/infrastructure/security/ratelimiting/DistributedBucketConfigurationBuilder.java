package com.panut.hospital_reservation_engine.infrastructure.security.ratelimiting;

import com.panut.hospital_reservation_engine.infrastructure.security.ratelimiting.config.Bucket4JConfig;
import io.github.bucket4j.BucketConfiguration;
import org.springframework.stereotype.Component;

import java.util.function.Supplier;

@Component
public class DistributedBucketConfigurationBuilder {
    private final Bucket4JConfig bucket4JConfig;

    public DistributedBucketConfigurationBuilder(Bucket4JConfig bucket4JConfig) {
        this.bucket4JConfig = bucket4JConfig;
    }

    public Supplier<BucketConfiguration> getApiBucketConfiguration() {
        return () ->  BucketConfiguration.builder()
                .addLimit(bucket4JConfig.getApi())
                .build();
    }

    public Supplier<BucketConfiguration> getAuthBucketConfiguration() {
        return () ->  BucketConfiguration.builder()
                .addLimit(bucket4JConfig.getAuth())
                .build();
    }

    public Supplier<BucketConfiguration> getSessionRefreshBucketConfiguration() {
        return () ->  BucketConfiguration.builder()
                .addLimit(bucket4JConfig.getSessionRefresh())
                .build();
    }

    public Supplier<BucketConfiguration> getTwoFactorBucketConfiguration() {
        return () ->  BucketConfiguration.builder()
                .addLimit(bucket4JConfig.getTwoFactor())
                .build();
    }


}
