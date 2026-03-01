package com.projectCosmetic.testType.cosmeticIngredient.repository;

import com.projectCosmetic.testType.cosmeticIngredient.domain.CosIngredient;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CosIngredientRepository extends JpaRepository<CosIngredient, Long> {
    void deleteAllByCosmeticId(Long cosmeticId);
}
