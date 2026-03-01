package com.projectCosmetic.testType.cosmeticIngredient.dto.request;

import com.projectCosmetic.testType.cosmeticIngredient.domain.Effect;
import com.projectCosmetic.testType.cosmeticIngredient.domain.Ingredient;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Getter
@NoArgsConstructor
public class IngredientCreateRequest {

    @NotBlank
    private String koreanName;

    @NotBlank
    private String engName;

    private Effect effect;

    public Ingredient toEntity(UUID uuid) {
        return Ingredient.builder()
                .ingredientId(uuid)
                .koreanName(koreanName)
                .engName(engName)
                .effect(effect)
                .build();
    }
}
