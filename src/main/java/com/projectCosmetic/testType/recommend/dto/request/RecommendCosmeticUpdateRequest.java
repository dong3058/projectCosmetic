package com.projectCosmetic.testType.recommend.dto.request;

import com.projectCosmetic.testType.cosmeticIngredient.domain.Effect;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.List;

@Getter
@NoArgsConstructor
public class RecommendCosmeticUpdateRequest {

    // null 허용 안 함 (빈 리스트로 전체 삭제 가능)
    @NotNull
    private List<Effect> effects;
}
