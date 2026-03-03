package com.projectCosmetic.testType.recommend.service;

import com.projectCosmetic.testType.cosmeticIngredient.domain.Cosmetic;
import com.projectCosmetic.testType.cosmeticIngredient.domain.Effect;
import com.projectCosmetic.testType.cosmeticIngredient.repository.CosmeticRepository;
import com.projectCosmetic.testType.recommend.domain.RecommendCosmetic;
import com.projectCosmetic.testType.recommend.repository.RecommendCosmeticRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class RecommendCosmeticService {

    private final RecommendCosmeticRepository recommendCosmeticRepository;
    private final CosmeticRepository cosmeticRepository;

    // 화장품 등록 시 CosmeticService.create()에서 호출
    public void create(Cosmetic cosmetic, List<Effect> effects) {
        if (effects == null || effects.isEmpty()) {
            return;
        }
        List<RecommendCosmetic> recommends = effects.stream()
                .map(effect -> RecommendCosmetic.of(cosmetic, effect))
                .toList();
        recommendCosmeticRepository.saveAll(recommends);
    }

    // 화장품의 추천 효과 목록 전체 교체 (기존 삭제 후 재생성)
    public void update(Long cosmeticId, List<Effect> effects) {
        Cosmetic cosmetic = cosmeticRepository.findById(cosmeticId)
                .orElseThrow(() -> new RuntimeException("화장품을 찾을 수 없습니다."));

        recommendCosmeticRepository.deleteAllByCosmeticId(cosmeticId);

        if (effects == null || effects.isEmpty()) {
            return;
        }
        List<RecommendCosmetic> recommends = effects.stream()
                .map(effect -> RecommendCosmetic.of(cosmetic, effect))
                .toList();
        recommendCosmeticRepository.saveAll(recommends);
    }

    // 화장품 삭제 시 CosmeticService.delete()에서 호출
    public void deleteAllByCosmeticId(Long cosmeticId) {
        recommendCosmeticRepository.deleteAllByCosmeticId(cosmeticId);
    }
}
