package com.projectCosmetic.testType.redis.service;

import lombok.RequiredArgsConstructor;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.data.redis.core.script.DefaultRedisScript;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.concurrent.TimeUnit;

@RequiredArgsConstructor
@Service
public class RedisUserInfoService {
    private final RedisTemplate<String,String> redisTemplate;
    private final static String authCodeKey="member-authcode-key-";
    private final static String verifiedEmailKey="member-verified-email-";
    private final static String userInfoKey="member-info-key-";
    private final static String userRefreshTokenKey="member-refresh-key-";
    private final StringRedisTemplate stringRedisTemplate;

    public void createAuthCode(String email,String authCode){
        redisTemplate.opsForValue().set(authCodeKey+email,authCode,300, TimeUnit.SECONDS);
    }
    // 인증코드 검증 + 삭제 + 인증완료 플래그 세팅을 Lua 스크립트로 원자적 처리
    public void checkAuthCodeAndMarkVerified(String email, String authCode){
        Long ans = stringRedisTemplate.execute(
                new DefaultRedisScript<>(RedisLuaScript.checkAuthCodeAndMarkVerified, Long.class),
                List.of(authCodeKey+email, verifiedEmailKey+email),
                authCode, String.valueOf(TimeUnit.MINUTES.toSeconds(10)));
        if(ans != 1){
            throw new RuntimeException("인증코드가 올바르지 않습니다.");
        }
    }

    // 인증완료 플래그 확인 + 삭제를 Lua 스크립트로 원자적 처리
    public void checkAndDeleteEmailVerified(String email){
        Long ans = stringRedisTemplate.execute(
                new DefaultRedisScript<>(RedisLuaScript.checkAndDeleteVerifiedEmail, Long.class),
                List.of(verifiedEmailKey+email));
        if(ans != 1){
            throw new RuntimeException("이메일 인증이 필요합니다.");
        }
    }
    public void setLoginUserInfo(Long id,String member,String refreshToken){
        stringRedisTemplate.execute(new DefaultRedisScript<>(RedisLuaScript.setLoginUserInfo),
                List.of(userInfoKey+id,userRefreshTokenKey+id)
                ,member,refreshToken,String.valueOf(TimeUnit.DAYS.toSeconds(30L)));
    }
    public void logOutUserInfo(Long id){
        stringRedisTemplate.execute(new DefaultRedisScript<>(RedisLuaScript.logOutUserInfo),
                List.of(userInfoKey+id,userRefreshTokenKey+id));
    }
    public void setRedisUserInfo(Long id,String member){
        String key=userInfoKey+id;
        Long ttl = redisTemplate.getExpire(key, TimeUnit.SECONDS);
        if (ttl != null && ttl > 0) {
            redisTemplate.opsForValue().set(key, member, ttl, TimeUnit.SECONDS);
        } else {
            redisTemplate.opsForValue().set(key, member,TimeUnit.DAYS.toSeconds(30L),TimeUnit.SECONDS);
        }
    }

    public String getUserInfo(Long id){
        return redisTemplate.opsForValue().get(userInfoKey+id);
    }

    public void saveRefreshToken(Long memberId,String refreshToken){
        redisTemplate.opsForValue().set(userRefreshTokenKey+memberId,refreshToken,30,TimeUnit.DAYS);
    }
    public Boolean existRefreshToken(Long memberId){
        return  redisTemplate.opsForValue().get(userRefreshTokenKey+memberId)!=null;
    }



}
