package com.panut.hospital_reservation_engine.api.data.authentication;

import com.panut.hospital_reservation_engine.core.model.infolist.twofactor.TwoFactorTypeEnum;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class TwoFactorRequest {
    @NotNull
    private TwoFactorTypeEnum requestedTwoFactorType;
}
