package com.projectCosmetic.testType.caculate.dto;

import com.projectCosmetic.testType.cosmeticIngredient.domain.Effect;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Getter
@NoArgsConstructor
public class CalculateDto {

    private UUID ingredientId;
    private String korName;
    private Effect effect;
    private Long order;

    @Builder
    public CalculateDto(UUID ingredientId, String korName, Effect effect, Long order) {
        this.ingredientId = ingredientId;
        this.korName = korName;
        this.effect = effect;
        this.order = order;
    }
}
