package com.projectCosmetic.testType.mail.service;

import com.projectCosmetic.testType.mail.domain.EmailType;
import com.projectCosmetic.testType.mail.domain.MailSend;
import com.projectCosmetic.testType.mail.util.MailFactory;
import com.projectCosmetic.testType.redis.service.RedisUserInfoService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class MailService {
    private final MailFactory mailFactory;
    private final RedisUserInfoService redisUserInfoService;
    public void sendAuthCode(String email, EmailType emailType){
        MailSend mailSend= mailFactory.supplyMailSend(emailType);
        mailSend.sendMail(email, UUID.randomUUID().toString());
    }

    public void checkAuthCode(String email, String authCode){
        redisUserInfoService.checkAuthCodeAndMarkVerified(email, authCode);
    }

}
