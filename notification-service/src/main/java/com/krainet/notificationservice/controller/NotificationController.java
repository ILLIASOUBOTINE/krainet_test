package com.krainet.notificationservice.controller;


import com.krainet.notificationservice.dto.NotificationRequestDto;
import com.krainet.notificationservice.service.EmailSenderService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestBody;

@RestController
@RequestMapping("/notifications")
@RequiredArgsConstructor
public class NotificationController {

    private final EmailSenderService emailSenderService;

    @PostMapping("/user-event")
    public ResponseEntity<Void> userEvent(@Valid @RequestBody NotificationRequestDto req) {
        String subject = String.format("%s пользователь %s.", req.getAction(), req.getUsername());
        String text = String.format("%s пользователь с именем - %s, паролем - %s и почтой - %s.",
                req.getAction(), req.getUsername(), req.getPassword(), req.getEmail());

        emailSenderService.sendToAdmins(req.getAdminEmails(), subject, text);
        return ResponseEntity.accepted().build();
    }
}
