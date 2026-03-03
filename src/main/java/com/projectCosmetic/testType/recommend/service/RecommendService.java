package com.projectCosmetic.testType.recommend.service;


import com.projectCosmetic.testType.cosmeticIngredient.domain.Effect;
import com.projectCosmetic.testType.personalInfo.dto.response.PersonalInfoResponse;
import com.projectCosmetic.testType.personalInfo.service.PersonalInfoService;
import com.projectCosmetic.testType.recommend.dto.response.RecommendCosmeticResponse;
import com.projectCosmetic.testType.util.Country;
import com.projectCosmetic.testType.util.aop.annotation.ImgAnnotation;
import com.querydsl.core.types.Projections;
import com.querydsl.core.types.dsl.StringPath;
import com.querydsl.jpa.impl.JPAQueryFactory;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

import static com.projectCosmetic.testType.cosmeticIngredient.domain.QCosmetic.*;
import static com.projectCosmetic.testType.recommend.domain.QRecommendCosmetic.*;

@Service
@RequiredArgsConstructor
public class RecommendService {

    private final PersonalInfoService personalInfoService;
    private final JPAQueryFactory jpaQueryFactory;

    @ImgAnnotation
    public List<RecommendCosmeticResponse> getProduct(Country country){
        List<PersonalInfoResponse> personalInfoResponseList=personalInfoService.readMyPersonalInfo();
        List<Effect> effects=personalInfoResponseList.stream().limit(3).map(x->{
            return x.getEffect();
        }).toList();

        StringPath namePath = country == Country.USA ? cosmetic.engName : cosmetic.koreanName;

        List<RecommendCosmeticResponse> recommendCosmeticResponses=
                jpaQueryFactory.select(Projections.constructor(RecommendCosmeticResponse.class,
                                cosmetic.id,
                                namePath,
                                recommendCosmetic.effect
                ))
                .from(recommendCosmetic)
                .join(cosmetic)
                .on(cosmetic.eq(recommendCosmetic.cosmetic))
                .where(recommendCosmetic.effect.in(effects))
                .fetch();
        return recommendCosmeticResponses;
    }
}
