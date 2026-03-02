package com.projectCosmetic.testType.caculate.repository;

import com.projectCosmetic.testType.caculate.dto.CalculateDto;
import com.projectCosmetic.testType.cosmeticIngredient.domain.Effect;
import com.projectCosmetic.testType.personalInfo.service.PersonalInfoService;
import com.querydsl.core.types.Projections;
import com.querydsl.jpa.impl.JPAQueryFactory;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.*;

import static com.projectCosmetic.testType.cosmeticIngredient.domain.QCosIngredient.*;
import static com.projectCosmetic.testType.cosmeticIngredient.domain.QIngredient.*;

@Repository
@RequiredArgsConstructor
public class CalculateRepository {

    private final JPAQueryFactory jpaQueryFactory;
    private final PersonalInfoService personalInfoService;

    private static final double MAX_SCORE      = 40.0;
    private static final double MIN_SCORE      = 30.0;
    private static final double PRIMARY_PERCENT   = 0.3;
    private static final double SECONDARY_PERCENT = 0.4;

    public double start(Long cosmeticId) {

        List<CalculateDto> calculateDtoList = jpaQueryFactory.select(Projections.constructor(
                        CalculateDto.class,
                        ingredient.ingredientId,
                        ingredient.koreanName,
                        ingredient.effect,
                        cosIngredient.order))
                .from(cosIngredient)
                .join(ingredient)
                .on(cosIngredient.ingredientId.eq(ingredient.ingredientId))
                .where(cosIngredient.cosmeticId.eq(cosmeticId))
                .orderBy(cosIngredient.order.asc())
                .fetch();

        if (calculateDtoList.isEmpty()) {
            return 0.0;
        }

        double count = calculateDtoList.getLast().getOrder();

        // 누적 구간 경계값
        double firstBound  = PRIMARY_PERCENT * count;                       // 상위 30% 경계
        double secondBound = (PRIMARY_PERCENT + SECONDARY_PERCENT) * count; // 상위 70% 경계

        // 구간별 가중치 = 구간 예산 / 구간 크기 (실제 구간 크기로 나눔)
        double firstWeight  = MAX_SCORE / firstBound;                   // 40 / 30%구간
        double secondWeight = MIN_SCORE / (secondBound - firstBound);   // 30 / 40%구간
        double thirdWeight  = MIN_SCORE / (count - secondBound);        // 30 / 30%구간

        // 유저 Effect 선호 점수 로드
        Map<Effect, Integer> userData = new HashMap<>();
        personalInfoService.readMyPersonalInfo()
                .forEach(x -> userData.put(x.getEffect(), x.getScore()));

        // 성분별 최고 점수 저장 (동일 성분이 여러 Effect를 가질 때 최대값 유지)
        Map<UUID, Double> value = new HashMap<>();
        calculateDtoList.forEach(x -> value.putIfAbsent(x.getIngredientId(), 0.0));

        calculateDtoList.forEach(x -> {
            int userScore = userData.getOrDefault(x.getEffect(), 0); // NPE 방지
            double weight = resolveWeight(x.getOrder(), firstBound, secondBound,
                    firstWeight, secondWeight, thirdWeight);
            updateIfHigher(value, x.getIngredientId(), weight, userScore);
        });

        return value.values().stream().mapToDouble(Double::doubleValue).sum();
    }

    private double resolveWeight(long order, double firstBound, double secondBound,
                                 double firstWeight, double secondWeight, double thirdWeight) {
        if (order <= firstBound) {
            return firstWeight;
        } else if (order <= secondBound) {
            return secondWeight;
        } else {
            return thirdWeight;
        }
    }

    private void updateIfHigher(Map<UUID, Double> value, UUID id, double weight, int userScore) {
        double val = weight * userScore;
        if (val > value.get(id)) {
            value.put(id, val);
        }
    }
}
