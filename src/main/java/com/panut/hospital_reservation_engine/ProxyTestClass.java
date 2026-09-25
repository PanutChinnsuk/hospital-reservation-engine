package com.panut.hospital_reservation_engine;

import com.panut.hospital_reservation_engine.infrastructure.aop.anno.UseCurrentUserIdIfProvidedUserIdIsNull;
import com.panut.hospital_reservation_engine.infrastructure.aop.anno.param.AutofillUserIdIfNull;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
public class ProxyTestClass {


    @UseCurrentUserIdIfProvidedUserIdIsNull
    public void anno1(@AutofillUserIdIfNull UUID userId) {

        System.out.println(userId);
    }
}
