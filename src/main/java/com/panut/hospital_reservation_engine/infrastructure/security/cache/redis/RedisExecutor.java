package com.panut.hospital_reservation_engine.infrastructure.security.cache.redis;

import com.panut.hospital_reservation_engine.application.SpringTransactionSynchronization;
import io.lettuce.core.RedisCommandTimeoutException;
import io.lettuce.core.RedisConnectionException;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.redis.RedisConnectionFailureException;
import org.springframework.transaction.support.TransactionSynchronizationManager;

import java.util.function.Supplier;

@Slf4j
@NoArgsConstructor(access = AccessLevel.PRIVATE)
public final class RedisExecutor {


    public static final <T> T executeWithFallback(Supplier<T> supplier) {
        try {
            return supplier.get();
        }catch (Exception e) {

            log.error(e.getLocalizedMessage());
            return null;
        }
    }

    public static final boolean execute(Runnable runnable) {
        try {
            if (TransactionSynchronizationManager.isActualTransactionActive()) {
                SpringTransactionSynchronization.runAfterTransaction(runnable);
            }else {
                runnable.run();
            }

            return true;
        }catch (Exception e) {

            log.error(e.getLocalizedMessage());
            return false;
        }
    }
}
