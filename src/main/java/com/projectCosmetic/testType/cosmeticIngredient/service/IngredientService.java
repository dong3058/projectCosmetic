package com.projectCosmetic.testType.cosmeticIngredient.service;

import com.projectCosmetic.testType.cosmeticIngredient.domain.Ingredient;
import com.projectCosmetic.testType.cosmeticIngredient.dto.request.IngredientCreateRequest;
import com.projectCosmetic.testType.cosmeticIngredient.dto.request.IngredientUpdateRequest;
import com.projectCosmetic.testType.cosmeticIngredient.dto.response.IngredientResponse;
import com.projectCosmetic.testType.cosmeticIngredient.repository.IngredientRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
@RequiredArgsConstructor
@Transactional
public class IngredientService {

    private final IngredientRepository ingredientRepository;

    public IngredientResponse create(IngredientCreateRequest request) {
        UUID uuid = ingredientRepository.findFirstByKoreanName(request.getKoreanName())
                .map(existing -> existing.getIngredientId())
                .orElse(UUID.randomUUID());

        return IngredientResponse.from(ingredientRepository.save(request.toEntity(uuid)));
    }

    @Transactional(readOnly = true)
    public Page<IngredientResponse> readAll(Pageable pageable) {
        return ingredientRepository.findAll(pageable)
                .map(IngredientResponse::from);
    }

    public IngredientResponse update(Long id, IngredientUpdateRequest request) {
        Ingredient ingredient = ingredientRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("성분을 찾을 수 없습니다."));

        if (request.getKoreanName() != null) ingredient.updateKoreanName(request.getKoreanName());
        if (request.getEngName() != null) ingredient.updateEngName(request.getEngName());
        if (request.getEffect() != null) ingredient.updateEffect(request.getEffect());

        return IngredientResponse.from(ingredient);
    }

    public void delete(Long id) {
        Ingredient ingredient = ingredientRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("성분을 찾을 수 없습니다."));
        ingredientRepository.delete(ingredient);
    }
}
