package com.projectCosmetic.testType.redis.service;

public class RedisLuaScript {

    // 차례대로 회원 정보 저장, 회원 refresh 토큰 저장
    public final static String setLoginUserInfo="redis.call(\"set\", KEYS[1], ARGV[1], \"EX\",ARGV[3])\n" +
            "redis.call(\"set\", KEYS[2], ARGV[2], \"EX\", ARGV[3])\n" +
            "\n";


    public final static String logOutUserInfo="redis.call(\"del\", KEYS[1],KEYS[2])\n";

    // 인증코드 검증 + 삭제 + 인증완료 플래그 세팅을 원자적으로 처리
    // KEYS[1]=authCodeKey, KEYS[2]=verifiedEmailKey
    // ARGV[1]=입력된 인증코드, ARGV[2]=verifiedEmail TTL(초)
    public final static String checkAuthCodeAndMarkVerified =
            "local authCode = redis.call(\"get\", KEYS[1])\n" +
            "if authCode == nil or authCode ~= ARGV[1] then\n" +
            "    return 0\n" +
            "else\n" +
            "    redis.call(\"del\", KEYS[1])\n" +
            "    redis.call(\"set\", KEYS[2], \"verified\", \"EX\", ARGV[2])\n" +
            "    return 1\n" +
            "end";

    // 인증완료 플래그 확인 + 삭제를 원자적으로 처리
    // KEYS[1]=verifiedEmailKey
    public final static String checkAndDeleteVerifiedEmail =
            "local value = redis.call(\"get\", KEYS[1])\n" +
            "if value == nil then\n" +
            "    return 0\n" +
            "else\n" +
            "    redis.call(\"del\", KEYS[1])\n" +
            "    return 1\n" +
            "end";

    // PersonalInfo Hash 전체 저장 + TTL 설정을 원자적으로 처리
    // KEYS[1] = hash key
    // ARGV[1] = TTL(초)
    // ARGV[2], ARGV[3] = field1, value1 / ARGV[4], ARGV[5] = field2, value2 ...
    public final static String savePersonalInfo =
            "for i = 2, #ARGV, 2 do\n" +
            "    redis.call('hset', KEYS[1], ARGV[i], ARGV[i+1])\n" +
            "end\n" +
            "redis.call('expire', KEYS[1], ARGV[1])\n" +
            "return 1";

    // PersonalInfo Hash 전체 조회
    // KEYS[1] = hash key
    // 키가 없으면 빈 리스트 반환 (캐시 미스 판단용)
    // 있으면 [field1, value1, field2, value2, ...] 형태로 반환
    public final static String getPersonalInfo =
            "if redis.call('exists', KEYS[1]) == 0 then\n" +
            "    return {}\n" +
            "end\n" +
            "return redis.call('hgetall', KEYS[1])";

    // PersonalInfo 특정 필드만 업데이트 (키 존재 여부 확인 + HSET 원자적 처리)
    // KEYS[1] = hash key
    // ARGV[1], ARGV[2] = field1, value1 / ARGV[3], ARGV[4] = field2, value2 ...
    // 키 없으면 0 반환, 성공하면 1 반환
    public final static String updatePersonalInfoFields =
            "if redis.call('exists', KEYS[1]) == 0 then\n" +
            "    return 0\n" +
            "end\n" +
            "for i = 1, #ARGV, 2 do\n" +
            "    redis.call('hset', KEYS[1], ARGV[i], ARGV[i+1])\n" +
            "end\n" +
            "return 1";

    // PersonalInfo Hash 삭제
    // KEYS[1] = hash key
    public final static String deletePersonalInfo =
            "return redis.call('del', KEYS[1])";
}
