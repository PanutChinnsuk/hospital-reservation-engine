package com.panut.hospital_reservation_engine.infrastructure.model;

import com.panut.hospital_reservation_engine.core.model.infolist.twofactor.TwoFactorTypeEnum;
import com.panut.hospital_reservation_engine.infrastructure.model.sharedmodel.TwoFactorSession;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;
import lombok.Getter;

import java.util.UUID;

@Entity
@Table(name = "two_factor_codes")
@Getter
public class TwoFactorCode {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "two_factor_code_id", updatable = false, columnDefinition = "BINARY(16)")
    private UUID twoFactorCodeId;



    @NotBlank
    @Column(name = "code", nullable = false, updatable = false)
    private String code;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "two_factor_type", nullable = false, updatable = false)
    private TwoFactorTypeEnum twoFactorTypeEnum;


    protected TwoFactorCode() {

    }

    @Builder
    public TwoFactorCode(String code,
                         TwoFactorTypeEnum twoFactorTypeEnum) {
        this.code = code;
        this.twoFactorTypeEnum = twoFactorTypeEnum;
    }
}
