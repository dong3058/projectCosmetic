package com.projectCosmetic.testType.cosmeticIngredient.repository;


import com.projectCosmetic.testType.cosmeticIngredient.domain.Cosmetic;
import com.projectCosmetic.testType.cosmeticIngredient.domain.QCosIngredient;
import com.projectCosmetic.testType.cosmeticIngredient.domain.QCosmetic;
import com.projectCosmetic.testType.cosmeticIngredient.domain.QIngredient;
import com.projectCosmetic.testType.cosmeticIngredient.dto.response.CosmeticResponse;
import com.querydsl.jpa.impl.JPAQueryFactory;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;

import java.util.List;

import static com.projectCosmetic.testType.cosmeticIngredient.domain.QCosIngredient.*;
import static com.projectCosmetic.testType.cosmeticIngredient.domain.QCosmetic.*;
import static com.projectCosmetic.testType.cosmeticIngredient.domain.QIngredient.*;

@Repository
@RequiredArgsConstructor
public class ProductRepository {

    private final JPAQueryFactory jpaQueryFactory;
    private final CosmeticRepository cosmeticRepository;

    public CosmeticResponse getOneCosmeticInfo(Long id) {
        Cosmetic cosmetic1 = cosmeticRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("화장품을 찾을 수 없습니다."));
        List<String> ingredientName = jpaQueryFactory.selectDistinct(ingredient.koreanName)
                .from(ingredient)
                .join(cosIngredient)
                .on(ingredient.ingredientId.eq(cosIngredient.ingredientId))
                .where(cosIngredient.cosmeticId.eq(id))
                .fetch();
        return CosmeticResponse.of(cosmetic1, ingredientName);
    }

    public Page<CosmeticResponse> getPagedCosmeticInfo(Pageable pageable) {
        List<Long> ids = jpaQueryFactory
                .select(cosmetic.id)
                .from(cosmetic)
                .offset(pageable.getOffset())
                .limit(pageable.getPageSize())
                .fetch();

        List<CosmeticResponse> content = ids.stream()
                .map(x->{
                   return CosmeticResponse.of(cosmeticRepository.findById(x).get(),List.of());})
                .toList();

        Long total = jpaQueryFactory.select(cosmetic.count()).from(cosmetic).fetchOne();
        return new PageImpl<>(content, pageable, total);
    }
}
