package com.projectCosmetic.testType.cosmeticIngredient.service;

import com.projectCosmetic.testType.cosmeticIngredient.domain.CosIngredient;
import com.projectCosmetic.testType.cosmeticIngredient.domain.Cosmetic;
import com.projectCosmetic.testType.cosmeticIngredient.domain.Ingredient;
import com.projectCosmetic.testType.cosmeticIngredient.dto.request.CosmeticCreateRequest;
import com.projectCosmetic.testType.cosmeticIngredient.dto.request.CosmeticPageRequest;
import com.projectCosmetic.testType.cosmeticIngredient.dto.request.CosmeticReadRequest;
import com.projectCosmetic.testType.cosmeticIngredient.dto.request.CosmeticUpdateRequest;
import com.projectCosmetic.testType.cosmeticIngredient.dto.response.CosmeticResponse;
import com.projectCosmetic.testType.cosmeticIngredient.repository.CosIngredientRepository;
import com.projectCosmetic.testType.cosmeticIngredient.repository.CosmeticRepository;
import com.projectCosmetic.testType.cosmeticIngredient.repository.IngredientRepository;
import com.projectCosmetic.testType.cosmeticIngredient.repository.ProductRepository;
import com.projectCosmetic.testType.recommend.service.RecommendCosmeticService;
import com.projectCosmetic.testType.util.aop.annotation.ImgAnnotation;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Arrays;
import java.util.List;
import java.util.stream.IntStream;

@Service
@RequiredArgsConstructor
@Transactional
public class CosmeticService {

    private final CosmeticRepository cosmeticRepository;
    private final IngredientRepository ingredientRepository;
    private final CosIngredientRepository cosIngredientRepository;
    private final ProductRepository productRepository;
    private final RecommendCosmeticService recommendCosmeticService;

    public CosmeticResponse create(CosmeticCreateRequest request) {
        // 1. Cosmetic 저장
        Cosmetic cosmetic = cosmeticRepository.save(request.toEntity());

        // 2. 쉼표로 성분명 분리
        List<String> ingredientNames = Arrays.stream(request.getIngredients().split(","))
                .map(String::trim)
                .filter(s -> !s.isEmpty())
                .toList();

        // 3. 성분명으로 검색 후 없으면 신규 생성, 순서(1부터)와 함께 CosIngredient 저장
        List<CosIngredient> cosIngredients = IntStream.range(0, ingredientNames.size())
                .mapToObj(i -> {
                    String name = ingredientNames.get(i);
                    Ingredient ingredient = ingredientRepository.findFirstByKoreanName(name)
                            .orElseGet(() -> ingredientRepository.save(
                                    Ingredient.builder().koreanName(name).build()
                            ));
                    return CosIngredient.builder()
                            .cosmeticId(cosmetic.getId())
                            .ingredientId(ingredient.getIngredientId())
                            .order((long) (i + 1))
                            .build();
                })
                .toList();

        cosIngredientRepository.saveAll(cosIngredients);

        // 추천 효과 등록 (요청에 effects가 있을 때만 생성)
        recommendCosmeticService.create(cosmetic, request.getEffects());

        return CosmeticResponse.of(cosmetic, ingredientNames);
    }

    @Transactional(readOnly = true)
    @ImgAnnotation
    public CosmeticResponse readOne(Long id, CosmeticReadRequest request) {
        return productRepository.getOneCosmeticInfo(id, request.getCountry());
    }

    @Transactional(readOnly = true)
    @ImgAnnotation
    public Page<CosmeticResponse> readAll(CosmeticPageRequest request) {
        return productRepository.getPagedCosmeticInfo(request.toPageable(), request.getCountry());
    }

    public CosmeticResponse update(Long id, CosmeticUpdateRequest request) {
        Cosmetic cosmetic = cosmeticRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("화장품을 찾을 수 없습니다."));

        if (request.getKoreanName() != null) cosmetic.updateKoreanName(request.getKoreanName());
        if (request.getEngName() != null) cosmetic.updateEngName(request.getEngName());
        if (request.getCompany() != null) cosmetic.updateCompany(request.getCompany());
        if (request.getCategory() != null) cosmetic.updateCategory(request.getCategory());

        return CosmeticResponse.of(cosmetic, List.of());
    }

    public void delete(Long id) {
        Cosmetic cosmetic = cosmeticRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("화장품을 찾을 수 없습니다."));
        cosIngredientRepository.deleteAllByCosmeticId(id);
        recommendCosmeticService.deleteAllByCosmeticId(id);
        cosmeticRepository.delete(cosmetic);
    }
}
