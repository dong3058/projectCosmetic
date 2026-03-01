package com.projectCosmetic.testType.mail.controller;

import com.projectCosmetic.testType.mail.domain.EmailType;
import com.projectCosmetic.testType.mail.dto.MailSendRequest;
import com.projectCosmetic.testType.mail.dto.MailVerifyRequest;
import com.projectCosmetic.testType.mail.service.MailService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/mail")
public class MailController {

    private final MailService mailService;

    @PostMapping("/send")
    public ResponseEntity<Void> send(@RequestBody @Valid MailSendRequest request) {
        mailService.sendAuthCode(request.getEmail(), EmailType.AUTH);
        return ResponseEntity.ok().build();
    }

    @PostMapping("/verify")
    public ResponseEntity<Void> verify(@RequestBody @Valid MailVerifyRequest request) {
        mailService.checkAuthCode(request.getEmail(), request.getAuthCode());
        return ResponseEntity.ok().build();
    }
}
