package com.panut.hospital_reservation_engine.application.backend.mail.body;


import com.panut.hospital_reservation_engine.core.model.infolist.mailsubject.MailSubjectEnum;
import com.panut.hospital_reservation_engine.core.model.infolist.twofactor.TwoFactorTypeEnum;
import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class MailData {
    private String email;
    private TwoFactorTypeEnum twoFactorTypeEnum;
    private String message;



}
