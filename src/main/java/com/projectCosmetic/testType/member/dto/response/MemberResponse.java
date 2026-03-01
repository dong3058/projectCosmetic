package com.projectCosmetic.testType.member.dto.response;

import com.projectCosmetic.testType.member.domain.Member;
import com.projectCosmetic.testType.util.Country;
import com.projectCosmetic.testType.util.Master;
import com.projectCosmetic.testType.util.MemberType;
import lombok.Builder;
import lombok.Getter;

import java.time.LocalDateTime;

@Getter
@Builder
public class MemberResponse {

    private Long id;
    private String email;
    private String nickName;
    private Country country;
    private MemberType memberType;
    private Master master;
    private LocalDateTime createDate;
    private LocalDateTime updateDate;

    public static MemberResponse from(Member member) {
        return MemberResponse.builder()
                .id(member.getId())
                .email(member.getEmail())
                .nickName(member.getNickName())
                .country(member.getCountry())
                .memberType(member.getMemberType())
                .master(member.getMaster())
                .createDate(member.getCreateDate())
                .updateDate(member.getUpdateDate())
                .build();
    }
}
