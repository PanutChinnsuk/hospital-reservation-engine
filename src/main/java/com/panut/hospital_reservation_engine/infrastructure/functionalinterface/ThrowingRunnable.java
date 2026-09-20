package com.panut.hospital_reservation_engine.infrastructure.functionalinterface;

@FunctionalInterface
public interface ThrowingRunnable {
    void run() throws Exception;
}
