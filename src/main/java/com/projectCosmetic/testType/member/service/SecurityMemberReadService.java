package com.projectCosmetic.testType.member.service;

import com.projectCosmetic.testType.member.domain.Member;
import com.projectCosmetic.testType.security.domain.CustomUserDetail;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

@Service
public class SecurityMemberReadService {
    public Member securityMemberRead(){
        CustomUserDetail customUserDetail=
                (CustomUserDetail) SecurityContextHolder.getContext().getAuthentication()
                        .getPrincipal();
        return customUserDetail.getMember();
    }
}
