package com.projectCosmetic.testType.member.service;

import com.projectCosmetic.testType.member.domain.Member;
import com.projectCosmetic.testType.member.dto.request.MemberCreateRequest;
import com.projectCosmetic.testType.member.dto.request.MemberUpdateRequest;
import com.projectCosmetic.testType.member.dto.response.MemberResponse;
import com.projectCosmetic.testType.member.repository.MemberRepositoryAdvance;
import com.projectCosmetic.testType.redis.service.RedisUserInfoService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional
public class MemberService {

    private final MemberRepositoryAdvance memberRepositoryAdvance;
    private final PasswordEncoder passwordEncoder;
    private final SecurityMemberReadService securityMemberReadService;
    private final RedisUserInfoService redisUserInfoService;

    public MemberResponse create(MemberCreateRequest request) {
        memberRepositoryAdvance.checkExist(request.getEmail());
        redisUserInfoService.checkAndDeleteEmailVerified(request.getEmail());
        String encodedPassword = passwordEncoder.encode(request.getPassword());
        Member saved = memberRepositoryAdvance.saveMember(request.toEntity(encodedPassword));
        return MemberResponse.from(saved);
    }

    @Transactional(readOnly = true)
    public MemberResponse readMe() {
        Member member = securityMemberReadService.securityMemberRead();
        return MemberResponse.from(member);
    }

    @Transactional(readOnly = true)
    public MemberResponse read(Long id) {
        Member member = memberRepositoryAdvance.findById(id)
                .orElseThrow(() -> new RuntimeException("회원을 찾을 수 없습니다."));
        return MemberResponse.from(member);
    }

    public MemberResponse update(MemberUpdateRequest request) {
        Long id = securityMemberReadService.securityMemberRead().getId();
        Member member = memberRepositoryAdvance.findById(id)
                .orElseThrow(() -> new RuntimeException("회원을 찾을 수 없습니다."));

        if (request.getNickName() != null) {
            member.updateNickName(request.getNickName());
        }
        if (request.getPassword() != null) {
            member.updatePassword(passwordEncoder.encode(request.getPassword()));
        }
        if (request.getCountry() != null) {
            member.updateCountry(request.getCountry());
        }

        return MemberResponse.from(member);
    }

    public void delete() {
        Long id = securityMemberReadService.securityMemberRead().getId();
        Member member = memberRepositoryAdvance.findById(id)
                .orElseThrow(() -> new RuntimeException("회원을 찾을 수 없습니다."));
        member.softDelete();
    }
}
