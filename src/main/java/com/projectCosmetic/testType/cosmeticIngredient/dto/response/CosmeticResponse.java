package com.projectCosmetic.testType.cosmeticIngredient.dto.response;

import com.projectCosmetic.testType.cosmeticIngredient.domain.Category;
import com.projectCosmetic.testType.cosmeticIngredient.domain.Cosmetic;
import com.projectCosmetic.testType.util.Country;
import com.projectCosmetic.testType.util.aop.extension.ImgExtension;
import lombok.Builder;
import lombok.Getter;

import java.util.List;

@Getter
@Builder
public class CosmeticResponse implements ImgExtension {

    private Long id;
    private String name;
    private String company;
    private Category category;
    private List<String> ingredients;
    private String imgUrl;


    @Override
    public void setImgUrl(String url) {
        this.imgUrl=url;
    }

    public static CosmeticResponse of(Cosmetic cosmetic, List<String> ingredients, Country country) {
        return CosmeticResponse.builder()
                .id(cosmetic.getId())
                .name(country.name().equals("KOREA") ? cosmetic.getKoreanName():cosmetic.getEngName())
                .company(cosmetic.getCompany())
                .category(cosmetic.getCategory())
                .ingredients(ingredients)
                .build();
    }

    public static CosmeticResponse of(Cosmetic cosmetic,List<String> ingredients){
        return CosmeticResponse.builder()
                .id(cosmetic.getId())
                .name(cosmetic.getKoreanName())
                .company(cosmetic.getCompany())
                .category(cosmetic.getCategory())
                .ingredients(ingredients)
                .build();
    }
}
