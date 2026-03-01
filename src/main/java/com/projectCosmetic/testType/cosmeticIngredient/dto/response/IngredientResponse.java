package com.projectCosmetic.testType.cosmeticIngredient.dto.response;

import com.projectCosmetic.testType.cosmeticIngredient.domain.Effect;
import com.projectCosmetic.testType.cosmeticIngredient.domain.Ingredient;
import lombok.Builder;
import lombok.Getter;

import java.util.UUID;

@Getter
@Builder
public class IngredientResponse {

    private Long id;
    private UUID ingredientId;
    private String koreanName;
    private String engName;
    private Effect effect;

    public static IngredientResponse from(Ingredient ingredient) {
        return IngredientResponse.builder()
                .id(ingredient.getId())
                .ingredientId(ingredient.getIngredientId())
                .koreanName(ingredient.getKoreanName())
                .engName(ingredient.getEngName())
                .effect(ingredient.getEffect())
                .build();
    }
}
