package com.projectCosmetic.testType.util.aop;

import com.projectCosmetic.testType.member.domain.Member;
import com.projectCosmetic.testType.member.service.SecurityMemberReadService;
import com.projectCosmetic.testType.util.Country;
import com.projectCosmetic.testType.util.aop.extension.LangExtension;
import com.projectCosmetic.testType.util.aop.annotation.LanguageAnnotation;
import lombok.RequiredArgsConstructor;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Component
@Aspect
@RequiredArgsConstructor
public class LanguageChooseAop {
    private final SecurityMemberReadService securityMemberReadService;

    @Before("@annotation(languageAnnotation)")
    public void validateDeleteOrDeadLine(JoinPoint joinPoint, LanguageAnnotation languageAnnotation){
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
