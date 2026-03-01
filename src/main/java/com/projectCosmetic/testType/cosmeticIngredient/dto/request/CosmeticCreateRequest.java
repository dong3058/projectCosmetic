package com.projectCosmetic.testType.cosmeticIngredient.dto.request;

import com.projectCosmetic.testType.cosmeticIngredient.domain.Category;
import com.projectCosmetic.testType.cosmeticIngredient.domain.Cosmetic;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.List;

@Getter
@NoArgsConstructor
public class CosmeticCreateRequest {

    @NotBlank
    private String koreanName;

    @NotBlank
    private String engName;

    @NotBlank
    private String company;

    @NotNull
    private Category category;

    @NotEmpty
    private String ingredients;

    public Cosmetic toEntity() {
        return Cosmetic.builder()
                .koreanName(koreanName)
                .engName(engName)
                .company(company)
                .category(category)
                .build();
    }
}
