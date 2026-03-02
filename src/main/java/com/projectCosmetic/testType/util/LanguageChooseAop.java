package com.projectCosmetic.testType.util;

import com.projectCosmetic.testType.member.domain.Member;
import com.projectCosmetic.testType.member.service.SecurityMemberReadService;
import lombok.RequiredArgsConstructor;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.Optional;

@Component
@Aspect
@RequiredArgsConstructor
public class LanguageChooseAop {
    private final SecurityMemberReadService securityMemberReadService;
    @Before("@annotation(languageAnnotation)")
    public void validateDeleteOrDeadLine(JoinPoint joinPoint,LanguageAnnotation languageAnnotation){
        Member member=securityMemberReadService.securityMemberRead();
        Object [] args=joinPoint.getArgs();
        Arrays.stream(args).filter(x->{
            if(x instanceof LangExtension){
                return true;
            }
            return false;
        }).forEach(x->{
            switch (member.getCountry()){
                case Country.USA -> {
                    ((LangExtension) x).settingLanguage(Country.USA);
                }
                default -> {
                    ((LangExtension) x).settingLanguage(Country.KOREA);
                }
            }
        });
    }
}
