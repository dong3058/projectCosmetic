package com.projectCosmetic.testType.personalInfo.repository;

import com.projectCosmetic.testType.member.domain.Member;
import com.projectCosmetic.testType.personalInfo.domain.PersonalInfo;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PersonalInfoRepository extends JpaRepository<PersonalInfo, Long> {

    List<PersonalInfo> findAllByMember(Member member);

    boolean existsByMember(Member member);
}
