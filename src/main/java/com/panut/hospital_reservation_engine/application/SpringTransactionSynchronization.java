package com.panut.hospital_reservation_engine.application;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.transaction.support.TransactionSynchronization;
import org.springframework.transaction.support.TransactionSynchronizationManager;

import java.util.Arrays;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
@Slf4j
public final class SpringTransactionSynchronization {


    public static final void runAfterTransaction(Runnable... runnables) {
        if (!TransactionSynchronizationManager.isActualTransactionActive()) {
            throw new IllegalStateException("No transaction active.");
        }

        TransactionSynchronizationManager.registerSynchronization(
                new TransactionSynchronization() {
                    @Override
                    public void afterCompletion(int status) {
                        if (status == STATUS_COMMITTED) {
                            log.info("Run after transaction completion. STATUS: STATUS_COMMITTED");


                            Arrays.stream(runnables).forEach(r -> {
                                 try {
                                     r.run();
                                 }catch (Exception e) {
                                     log.error(e.getLocalizedMessage());
                                 }

                                }
                            );
                        }

                        if (status == STATUS_UNKNOWN) {
                            log.info("Run after transaction completion. STATUS: STATUS_UNKNOWN");

                        }

                        if (status == STATUS_ROLLED_BACK) {
                            log.info("Run after transaction completion. STATUS: STATUS_ROLLED_BACK");

                        }

                    }
                }
        );
    }
}
