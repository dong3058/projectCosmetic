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
}
