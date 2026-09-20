package com.panut.hospital_reservation_engine.application.backend.mail;

import com.panut.hospital_reservation_engine.application.backend.mail.body.MailData;
import com.panut.hospital_reservation_engine.core.model.infolist.mailsubject.MailSubjectEnum;
import lombok.extern.slf4j.Slf4j;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;


@Service
@Slf4j
public class MailSenderService {
    private final JavaMailSender javaMailSender;

    public MailSenderService(JavaMailSender javaMailSender) {
        this.javaMailSender = javaMailSender;
    }

    @Async
    public void send(MailData mailData) {
        String subject = mailData.getTwoFactorTypeEnum().asSubjectHeader();

        SimpleMailMessage msg = new SimpleMailMessage();
        msg.setSubject(subject);
        msg.setText(mailData.getMessage());
        msg.setTo(mailData.getEmail());
        log.info("Mail data created. Sending to email, subject:" + subject);

        javaMailSender.send(msg);
        log.info("Email sent.");
    }
}
