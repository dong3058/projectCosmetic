package com.projectCosmetic.testType.mail.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor
public class MailVerifyRequest {

    @NotBlank
    @Email
    private String email;

    @NotBlank
    private String authCode;
}
