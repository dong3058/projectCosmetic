package com.projectCosmetic.testType.personalInfo.service;

import com.projectCosmetic.testType.cosmeticIngredient.domain.Effect;
import com.projectCosmetic.testType.member.domain.Member;
import com.projectCosmetic.testType.member.service.SecurityMemberReadService;
import com.projectCosmetic.testType.personalInfo.domain.PersonalInfo;
import com.projectCosmetic.testType.personalInfo.domain.QPersonalInfo;
import com.projectCosmetic.testType.personalInfo.dto.request.PersonalInfoCreateRequest;
import com.projectCosmetic.testType.personalInfo.dto.request.PersonalInfoUpdateRequest;
import com.projectCosmetic.testType.personalInfo.dto.response.PersonalInfoResponse;
import com.projectCosmetic.testType.redis.service.RedisPersonalInfoService;
import com.projectCosmetic.testType.personalInfo.repository.PersonalInfoRepository;
import com.querydsl.core.Tuple;
import com.querydsl.core.types.EntityPath;
import com.querydsl.core.types.Projections;
import com.querydsl.jpa.impl.JPAQuery;
import com.querydsl.jpa.impl.JPAQueryFactory;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import static com.projectCosmetic.testType.personalInfo.domain.QPersonalInfo.*;

@Service
@RequiredArgsConstructor
@Transactional
public class PersonalInfoService {

    private final PersonalInfoRepository personalInfoRepository;
    private final SecurityMemberReadService securityMemberReadService;
    private final RedisPersonalInfoService redisPersonalInfoService;
    private final JPAQueryFactory jpaQueryFactory;

    /**
     * Effect enum 개수만큼 PersonalInfo 생성
     * - 유저가 입력한 Effect → 해당 score 사용
     * - 입력하지 않은 Effect → 0점
     * - DB 저장 후 Redis Hash에도 캐싱
     */
    public List<PersonalInfoResponse> create(PersonalInfoCreateRequest request) {
        Member member = securityMemberReadService.securityMemberRead();

        if (personalInfoRepository.existsByMember(member)) {
            throw new RuntimeException("이미 PersonalInfo가 존재합니다.");
        }

        Map<Effect, Integer> scoreMap = (request.getScoreMap() != null)
                ? request.getScoreMap()
                : Map.of();

        List<PersonalInfo> personalInfoList = Arrays.stream(Effect.values())
                .map(effect -> PersonalInfo.builder()
                        .member(member)
                        .effect(effect)
                        .score(scoreMap.getOrDefault(effect, 0))
                        .build())
                .collect(Collectors.toList());

        List<PersonalInfoResponse> result = personalInfoRepository.saveAll(personalInfoList).stream()
                .map(PersonalInfoResponse::from)
                .collect(Collectors.toList());

        // DB 저장 후 Redis Hash에 캐싱
        redisPersonalInfoService.save(member.getId(), result);

        return result;
    }

    /**
     * 전달된 Effect의 score만 업데이트
     * - DB 업데이트 후 Redis Hash 필드도 갱신
     */
    public List<PersonalInfoResponse> update(PersonalInfoUpdateRequest request) {
        Member member = securityMemberReadService.securityMemberRead();

        List<PersonalInfo> personalInfoList = personalInfoRepository.findAllByMember(member);

        if (personalInfoList.isEmpty()) {
            throw new RuntimeException("PersonalInfo가 존재하지 않습니다. 먼저 생성해주세요.");
        }

        Map<Effect, Integer> scoreMap = request.getScoreMap();

        List<PersonalInfoResponse> updatedResponses = new ArrayList<>();

        if (scoreMap != null) {
            personalInfoList.forEach(info -> {
                Integer newScore = scoreMap.get(info.getEffect());
                if (newScore != null) {
                    info.updateScore(newScore);
                    updatedResponses.add(PersonalInfoResponse.from(info));
                }
            });
        }

        // 변경된 필드만 Lua 스크립트로 원자적 업데이트
        redisPersonalInfoService.updateFields(member.getId(), updatedResponses);

        return personalInfoList.stream()
                .map(PersonalInfoResponse::from)
                .collect(Collectors.toList());
    }

    /**
     * 조회: Redis 캐시 우선 (Cache-Aside)
     * 1. Redis에 존재하면 Redis에서 반환
     * 2. 캐시 미스 → DB 조회 → Redis에 캐싱 후 반환
     */
    @Transactional(readOnly = true)
    public List<PersonalInfoResponse> readMyPersonalInfo() {
        Member member = securityMemberReadService.securityMemberRead();

        // 1. Redis 캐시 조회
        List<PersonalInfoResponse> cached = redisPersonalInfoService.getAll(member.getId());
        if (cached != null) {
            return cached;
        }
        List<PersonalInfoResponse> result=jpaQueryFactory.select(Projections.constructor(
                PersonalInfoResponse.class,
                personalInfo.id,
                personalInfo.effect,
                personalInfo.score
                ))
                .from(personalInfo)
                .where(personalInfo.member.eq(member))
                .orderBy(personalInfo.score.desc())
                .fetch();
        // 3. Redis에 캐싱
        if (!result.isEmpty()) {
            redisPersonalInfoService.save(member.getId(), result);
        }

        return result;
    }
}
