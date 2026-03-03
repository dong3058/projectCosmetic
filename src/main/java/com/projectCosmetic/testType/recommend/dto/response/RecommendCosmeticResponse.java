package com.projectCosmetic.testType.recommend.dto.response;


import com.projectCosmetic.testType.cosmeticIngredient.domain.Effect;
import com.projectCosmetic.testType.util.aop.extension.ImgExtension;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor
public class RecommendCosmeticResponse implements ImgExtension {

    private Long cosmeticId;
    private String cosmeticName;
    private Effect effect;
    private String imgUrl;

    @Builder
    public RecommendCosmeticResponse(Long cosmeticId, String cosmeticName, Effect effect) {
        this.cosmeticId = cosmeticId;
        this.cosmeticName = cosmeticName;
        this.effect = effect;
    }
    @Override
    public void setImgUrl(String imgUrl) {
        this.imgUrl=imgUrl;
    }
    @Override
    public String getName() {
        return this.cosmeticName;
    }
}
