package com.krainet.notificationservice.service;

import lombok.RequiredArgsConstructor;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

import java.util.List;

@RequiredArgsConstructor
@Service
public class EmailSenderService {

    private final JavaMailSender mailSender;

    public void sendToAdmins(List<String> adminEmails, String subject, String text) {
        for (String adminEmail : adminEmails) {
            try {
                SimpleMailMessage msg = new SimpleMailMessage();
                msg.setTo(adminEmail);
                msg.setSubject(subject);
                msg.setText(text);
                mailSender.send(msg);
            } catch (Exception e) {
                System.err.printf("Ошибка при отправке письма админу %s: %s%n", adminEmail, e.getMessage());
            }

        }
    }
}
