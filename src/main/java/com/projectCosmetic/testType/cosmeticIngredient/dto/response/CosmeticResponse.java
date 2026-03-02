package com.projectCosmetic.testType.cosmeticIngredient.dto.response;

import com.projectCosmetic.testType.cosmeticIngredient.domain.Category;
import com.projectCosmetic.testType.cosmeticIngredient.domain.Cosmetic;
import com.projectCosmetic.testType.util.Country;
import lombok.Builder;
import lombok.Getter;

import java.util.List;

@Getter
@Builder
public class CosmeticResponse {

    private Long id;
    private String name;
    private String company;
    private Category category;
    private List<String> ingredients;

    public static CosmeticResponse of(Cosmetic cosmetic, List<String> ingredients, Country country) {
        return CosmeticResponse.builder()
                .id(cosmetic.getId())
                .name(country.name().equals("KOREA") ? cosmetic.getKoreanName():cosmetic.getEngName())
                .company(cosmetic.getCompany())
                .category(cosmetic.getCategory())
                .ingredients(ingredients)
                .build();
    }
}
