package com.panut.hospital_reservation_engine.asserts;

import java.util.Arrays;

public class AboveZero {

    public static boolean of(int... any) {
        return Arrays.stream(any).allMatch(a -> a > 0);
    }
}
