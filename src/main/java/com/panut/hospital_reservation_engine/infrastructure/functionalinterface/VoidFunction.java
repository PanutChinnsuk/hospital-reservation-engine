package com.panut.hospital_reservation_engine.infrastructure.functionalinterface;

@FunctionalInterface
public interface VoidFunction<P1,P2,P3> {
    void apply(P1 p1, P2 p2, P3 p3);

}
