package com.projectCosmetic.testType.cosmeticIngredient.repository;


import com.projectCosmetic.testType.cosmeticIngredient.domain.Cosmetic;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CosmeticRepository extends JpaRepository<Cosmetic, Long> {
}
