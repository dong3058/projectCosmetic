package com.projectCosmetic.testType.personalInfo.domain;

import com.projectCosmetic.testType.cosmeticIngredient.domain.Effect;
import com.projectCosmetic.testType.member.domain.Member;
import jakarta.persistence.*;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Getter
@NoArgsConstructor
public class PersonalInfo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "member_id")
    private Member member;

    @Enumerated(EnumType.STRING)
    private Effect effect;

    private Integer score;

    @Builder
    public PersonalInfo(Member member, Effect effect, Integer score) {
        this.member = member;
        this.effect = effect;
        this.score = score;
    }

    public void updateScore(Integer score) {
        this.score = score;
    }
}
