package com.projectCosmetic.testType.personalInfo.dto.request;

import com.projectCosmetic.testType.cosmeticIngredient.domain.Effect;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.Map;

@Getter
@NoArgsConstructor
public class PersonalInfoUpdateRequest {

    // 수정할 Effect와 변경할 score만 전달
    private Map<Effect, Integer> scoreMap;
}
