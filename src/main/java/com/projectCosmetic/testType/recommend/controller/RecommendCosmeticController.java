package com.projectCosmetic.testType.recommend.controller;

import com.projectCosmetic.testType.cosmeticIngredient.domain.Effect;
import com.projectCosmetic.testType.recommend.dto.request.RecommendCosmeticUpdateRequest;
import com.projectCosmetic.testType.recommend.dto.request.RecommendRequest;
import com.projectCosmetic.testType.recommend.dto.response.RecommendCosmeticResponse;
import com.projectCosmetic.testType.recommend.service.RecommendCosmeticService;
import com.projectCosmetic.testType.recommend.service.RecommendService;
import com.projectCosmetic.testType.util.aop.annotation.LanguageAnnotation;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/recommend")
@RequiredArgsConstructor
public class RecommendCosmeticController {

    private final RecommendCosmeticService recommendCosmeticService;
    private final RecommendService recommendService;

    // 특정 화장품의 추천 효과 목록 수정 (MASTER 권한 필요)
    @PutMapping("/admin/update/{cosmeticId}")
    public ResponseEntity<Void> update(
            @PathVariable Long cosmeticId,
            @RequestBody @Valid RecommendCosmeticUpdateRequest request) {
        recommendCosmeticService.update(cosmeticId, request.getEffects());
        return ResponseEntity.ok().build();
    }

    @LanguageAnnotation
    @GetMapping("/get/cosmetic")
    public ResponseEntity<Map<Effect,List<RecommendCosmeticResponse>>> getRecommendResponse(
            @RequestBody RecommendRequest request){
        Map<Effect, List<RecommendCosmeticResponse>> ans = recommendService.getProduct(request.getCountry()).stream()
                .collect(Collectors.groupingBy(RecommendCosmeticResponse::getEffect));
        return ResponseEntity.ok(ans);
    }
}
