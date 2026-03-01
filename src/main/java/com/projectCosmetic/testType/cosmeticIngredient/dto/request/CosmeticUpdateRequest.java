package com.projectCosmetic.testType.cosmeticIngredient.dto.request;

import com.projectCosmetic.testType.cosmeticIngredient.domain.Category;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor
public class CosmeticUpdateRequest {
    private String koreanName;
    private String engName;
    private String company;
    private Category category;
}
