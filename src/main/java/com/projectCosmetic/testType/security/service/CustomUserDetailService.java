package com.projectCosmetic.testType.security.service;

import com.projectCosmetic.testType.member.domain.Member;
import com.projectCosmetic.testType.member.repository.MemberRepositoryAdvance;
import com.projectCosmetic.testType.security.domain.CustomUserDetail;
import com.projectCosmetic.testType.util.MemberType;
import org.apache.catalina.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class CustomUserDetailService implements UserDetailsService {
    private MemberRepositoryAdvance memberRepository;


    public CustomUserDetailService(MemberRepositoryAdvance memberRepository) {
        this.memberRepository=memberRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {

        Optional<Member> member=memberRepository.findByEmail(username);
        if(member.isEmpty()||member.get().getDeleted()){
            throw new RuntimeException("존재하지 않는 회원입니다");
        }
        if(member.get().getMemberType()!= MemberType.LOCAL){
            throw new RuntimeException("일반 회원이 아닙니다");
        }
        return new CustomUserDetail(member.get());
    }
}
