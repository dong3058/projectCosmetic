package com.projectCosmetic.testType.member.dto.request;

import com.projectCosmetic.testType.member.domain.Member;
import com.projectCosmetic.testType.util.Country;
import com.projectCosmetic.testType.util.Master;
import com.projectCosmetic.testType.util.MemberType;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor
public class MemberCreateRequest {

    @NotBlank
    @Email
    private String email;

    @NotBlank
    @Size(min = 2, max = 20)
    private String nickName;

    @NotBlank
    @Size(min = 8)
    private String password;

    @NotNull
    private Country country;

    public Member toEntity(String encodedPassword) {
        return Member.builder()
                .email(email)
                .nickName(nickName)
                .password(encodedPassword)
                .country(country)
                .memberType(MemberType.LOCAL)
                .master(Master.NORMAL)
                .build();
    }
}
