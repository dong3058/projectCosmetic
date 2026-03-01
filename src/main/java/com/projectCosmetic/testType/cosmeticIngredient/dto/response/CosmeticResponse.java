package com.projectCosmetic.testType.cosmeticIngredient.dto.response;

import com.projectCosmetic.testType.cosmeticIngredient.domain.Category;
import com.projectCosmetic.testType.cosmeticIngredient.domain.Cosmetic;
import lombok.Builder;
import lombok.Getter;

import java.util.List;

@Getter
@Builder
public class CosmeticResponse {

    private Long id;
    private String koreanName;
    private String engName;
    private String company;
    private Category category;
    private List<String> ingredients;

    public static CosmeticResponse of(Cosmetic cosmetic, List<String> ingredients) {
        return CosmeticResponse.builder()
                .id(cosmetic.getId())
                .koreanName(cosmetic.getKoreanName())
                .engName(cosmetic.getEngName())
                .company(cosmetic.getCompany())
                .category(cosmetic.getCategory())
                .ingredients(ingredients)
                .build();
    }
}
