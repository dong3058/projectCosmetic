package com.projectCosmetic.testType.mail.domain;

public interface MailSend {
    EmailType checkType();
    void sendMail(String email,Object data);
}
