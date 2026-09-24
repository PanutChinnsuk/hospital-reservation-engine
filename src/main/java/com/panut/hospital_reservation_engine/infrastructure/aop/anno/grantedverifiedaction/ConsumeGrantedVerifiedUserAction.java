package com.panut.hospital_reservation_engine.infrastructure.aop.anno.grantedverifiedaction;

import com.panut.hospital_reservation_engine.core.model.infolist.twofactor.TwoFactorTypeEnum;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.METHOD)
public @interface ConsumeGrantedVerifiedUserAction {
    TwoFactorTypeEnum value();
}
