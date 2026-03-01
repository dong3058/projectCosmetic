package com.projectCosmetic.testType.cosmeticIngredient.dto.request;

import com.projectCosmetic.testType.cosmeticIngredient.domain.Effect;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor
public class IngredientUpdateRequest {
    private String koreanName;
    private String engName;
    private Effect effect;
}
