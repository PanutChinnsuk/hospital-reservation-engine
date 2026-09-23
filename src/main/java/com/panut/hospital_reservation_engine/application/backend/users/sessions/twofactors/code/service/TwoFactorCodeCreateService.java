package com.panut.hospital_reservation_engine.application.backend.users.sessions.twofactors.code.service;

import com.panut.hospital_reservation_engine.application.backend.users.sessions.twofactors.code.TwoFactorCodeEntityManager;
import com.panut.hospital_reservation_engine.application.encoder.EncoderService;
import com.panut.hospital_reservation_engine.core.model.infolist.twofactor.TwoFactorTypeEnum;
import com.panut.hospital_reservation_engine.infrastructure.model.TwoFactorCode;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class TwoFactorCodeCreateService {
    private final TwoFactorCodeEntityManager twoFactorCodeEntityManager;


    public TwoFactorCodeCreateService(TwoFactorCodeEntityManager twoFactorCodeEntityManager) {
        this.twoFactorCodeEntityManager = twoFactorCodeEntityManager;

    }



    public TwoFactorCode createCode(final String code,
                                    final TwoFactorTypeEnum twoFactorTypeEnum) {

        TwoFactorCode twoFactorCode = twoFactorCodeEntityManager.save(
                TwoFactorCode.builder()
                        .code(code)
                        .twoFactorTypeEnum(twoFactorTypeEnum)
                        .build()
        );

        log.info("Created two factor code.");

        return twoFactorCode;
    }
}
