package com.projectCosmetic.testType.mail.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor
public class MailSendRequest {

    @NotBlank
    @Email
    private String email;
}
