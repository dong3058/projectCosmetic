package com.projectCosmetic.testType.personalInfo.dto.response;

import com.projectCosmetic.testType.cosmeticIngredient.domain.Effect;
import com.projectCosmetic.testType.personalInfo.domain.PersonalInfo;
import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class PersonalInfoResponse {

    private Long id;
    private Effect effect;
    private Integer score;

    public static PersonalInfoResponse from(PersonalInfo personalInfo) {
        return PersonalInfoResponse.builder()
                .id(personalInfo.getId())
                .effect(personalInfo.getEffect())
                .score(personalInfo.getScore())
                .build();
    }
}
