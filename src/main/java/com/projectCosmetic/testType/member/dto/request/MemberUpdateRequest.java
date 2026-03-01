package com.projectCosmetic.testType.member.dto.request;

import com.projectCosmetic.testType.util.Country;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor
public class MemberUpdateRequest {

    @Size(min = 2, max = 20)
    private String nickName;

    @Size(min = 8)
    private String password;

    private Country country;
}
