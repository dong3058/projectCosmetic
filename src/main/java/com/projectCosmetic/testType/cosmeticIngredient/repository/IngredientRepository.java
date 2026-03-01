package com.projectCosmetic.testType.cosmeticIngredient.repository;

import com.projectCosmetic.testType.cosmeticIngredient.domain.Ingredient;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface IngredientRepository extends JpaRepository<Ingredient, Long> {
    Optional<Ingredient> findFirstByKoreanName(String koreanName);

}
