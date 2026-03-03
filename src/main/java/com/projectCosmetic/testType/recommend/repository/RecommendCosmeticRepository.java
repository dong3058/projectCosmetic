package com.projectCosmetic.testType.recommend.repository;

import com.projectCosmetic.testType.recommend.domain.RecommendCosmetic;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface RecommendCosmeticRepository extends JpaRepository<RecommendCosmetic, Long> {

    List<RecommendCosmetic> findAllByCosmeticId(Long cosmeticId);

    @Modifying
    @Query("DELETE FROM RecommendCosmetic rc WHERE rc.cosmetic.id = :cosmeticId")
    void deleteAllByCosmeticId(@Param("cosmeticId") Long cosmeticId);
}
