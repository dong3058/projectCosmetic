package com.projectCosmetic.testType.redis.service;

import com.projectCosmetic.testType.cosmeticIngredient.domain.Effect;
import com.projectCosmetic.testType.personalInfo.dto.response.PersonalInfoResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.data.redis.core.script.DefaultRedisScript;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;

@Service
@RequiredArgsConstructor
public class RedisPersonalInfoService {

    private final StringRedisTemplate stringRedisTemplate;

    private static final String PERSONAL_INFO_KEY = "personal-info-key-";
    private static final long TTL_SECONDS = TimeUnit.DAYS.toSeconds(7L);

    /**
     * PersonalInfo 전체를 Hash로 원자적 저장 (HMSET + EXPIRE)
     * KEYS[1] = hash key
     * ARGV[1] = TTL(초), ARGV[2..N] = field, value 쌍
     */
    public void save(Long memberId, List<PersonalInfoResponse> personalInfoList) {
        String key = PERSONAL_INFO_KEY + memberId;

        List<String> args = new ArrayList<>();
        args.add(String.valueOf(TTL_SECONDS));
        personalInfoList.forEach(p -> {
            args.add(p.getEffect().name());
            args.add(String.valueOf(p.getScore()));
        });

        stringRedisTemplate.execute(
                new DefaultRedisScript<>(RedisLuaScript.savePersonalInfo, Long.class),
                List.of(key),
                args.toArray(new String[0])
        );
    }

    /**
     * PersonalInfo 전체 조회 (EXISTS + HGETALL 원자적 처리)
     * 캐시 미스(빈 리스트) 시 null 반환
     * 캐시 히트 시 [field1, value1, field2, value2, ...] 파싱 후 반환
     */
    public List<PersonalInfoResponse> getAll(Long memberId) {
        String key = PERSONAL_INFO_KEY + memberId;

        List<String> flatList = stringRedisTemplate.execute(
                new DefaultRedisScript<>(RedisLuaScript.getPersonalInfo, List.class),
                List.of(key)
        );

        // 빈 리스트 = 캐시 미스
        if (flatList == null || flatList.isEmpty()) {
            return null;
        }

        // [field1, value1, field2, value2, ...] → PersonalInfoResponse 변환
        List<PersonalInfoResponse> result = new ArrayList<>();
        for (int i = 0; i < flatList.size(); i += 2) {
            Effect effect = Effect.valueOf(flatList.get(i));
            int score = Integer.parseInt(flatList.get(i + 1));
            result.add(PersonalInfoResponse.builder()
                    .effect(effect)
                    .score(score)
                    .build());
        }
        return result;
    }

    /**
     * 수정된 Effect 필드만 원자적으로 업데이트 (EXISTS + HSET)
     * 키가 없으면 0 반환 (캐시 증발 → 스킵)
     * 성공하면 1 반환
     */
    public void updateFields(Long memberId, List<PersonalInfoResponse> updatedList) {
        if (updatedList.isEmpty()) {
            return;
        }

        String key = PERSONAL_INFO_KEY + memberId;

        List<String> args = new ArrayList<>();
        updatedList.forEach(p -> {
            args.add(p.getEffect().name());
            args.add(String.valueOf(p.getScore()));
        });

        stringRedisTemplate.execute(
                new DefaultRedisScript<>(RedisLuaScript.updatePersonalInfoFields, Long.class),
                List.of(key),
                args.toArray(new String[0])
        );
    }

    /**
     * PersonalInfo Hash 삭제
     */
    public void delete(Long memberId) {
        stringRedisTemplate.execute(
                new DefaultRedisScript<>(RedisLuaScript.deletePersonalInfo, Long.class),
                List.of(PERSONAL_INFO_KEY + memberId)
        );
    }
}
