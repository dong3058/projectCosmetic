package com.projectCosmetic.testType.util.aop;


import com.projectCosmetic.testType.util.aop.annotation.ImgAnnotation;
import com.projectCosmetic.testType.util.aop.extension.ImgExtension;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@Aspect
public class ExternalInfoAop {
    @Around("@annotation(imgAnnotation)")
    public Object around(ProceedingJoinPoint joinPoint, ImgAnnotation imgAnnotation) throws Throwable {
        Object result = joinPoint.proceed();
        switch (result) {
            case List<?> list -> {
                // List 전용 로직
                list.stream()
                        .filter(item -> item instanceof ImgExtension)
                        .map(item -> (ImgExtension) item)
                        .forEach(item -> System.out.println("리스트 처리로직"));
            }
            case Page<?> page -> {
                // Page 전용 로직
                page.stream()
                        .filter(item -> item instanceof ImgExtension)
                        .map(item -> (ImgExtension) item)
                        .forEach(item -> System.out.println("페이지 처리 로직"));
            }
            default -> {
            }

        }
        return result;
    }
}
