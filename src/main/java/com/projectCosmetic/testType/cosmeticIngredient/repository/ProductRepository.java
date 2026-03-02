package com.projectCosmetic.testType.cosmeticIngredient.repository;


import com.projectCosmetic.testType.cosmeticIngredient.domain.Cosmetic;
import com.projectCosmetic.testType.cosmeticIngredient.domain.QCosIngredient;
import com.projectCosmetic.testType.cosmeticIngredient.domain.QCosmetic;
import com.projectCosmetic.testType.cosmeticIngredient.domain.QIngredient;
import com.projectCosmetic.testType.cosmeticIngredient.dto.response.CosmeticResponse;
import com.projectCosmetic.testType.util.Country;
import com.querydsl.core.types.dsl.StringPath;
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

    public CosmeticResponse getOneCosmeticInfo(Long id, Country country) {
        Cosmetic cosmetic1 = cosmeticRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("화장품을 찾을 수 없습니다."));
        StringPath namePath = country == Country.USA ? ingredient.engName : ingredient.koreanName;
        List<String> ingredientName = jpaQueryFactory.selectDistinct(namePath)
                .from(ingredient)
                .join(cosIngredient)
                .on(ingredient.ingredientId.eq(cosIngredient.ingredientId))
                .where(cosIngredient.cosmeticId.eq(id))
                .fetch();
        return CosmeticResponse.of(cosmetic1, ingredientName,country);
    }

    public Page<CosmeticResponse> getPagedCosmeticInfo(Pageable pageable, Country country) {
        List<Long> ids = jpaQueryFactory
                .select(cosmetic.id)
                .from(cosmetic)
                .offset(pageable.getOffset())
                .limit(pageable.getPageSize())
                .fetch();

        List<CosmeticResponse> content = ids.stream()
                .map(x -> {
                    StringPath namePath = country == Country.USA ? ingredient.engName : ingredient.koreanName;
                    List<String> ingredientNames = jpaQueryFactory.selectDistinct(namePath)
                            .from(ingredient)
                            .join(cosIngredient)
                            .on(ingredient.ingredientId.eq(cosIngredient.ingredientId))
                            .where(cosIngredient.cosmeticId.eq(x))
                            .fetch();
                    return CosmeticResponse.of(cosmeticRepository.findById(x).get(), ingredientNames,country);
                })
                .toList();

        Long total = jpaQueryFactory.select(cosmetic.count()).from(cosmetic).fetchOne();
        return new PageImpl<>(content, pageable, total);
    }
}
