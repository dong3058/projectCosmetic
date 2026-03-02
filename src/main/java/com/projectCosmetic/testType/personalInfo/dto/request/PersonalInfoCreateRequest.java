package com.projectCosmetic.testType.personalInfo.dto.request;

import com.projectCosmetic.testType.cosmeticIngredient.domain.Effect;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.Map;

@Getter
@NoArgsConstructor
public class PersonalInfoCreateRequest {

    // key: Effect, value: score
    // 입력하지 않은 Effect는 0점으로 처리됨
    private Map<Effect, Integer> scoreMap;
}
