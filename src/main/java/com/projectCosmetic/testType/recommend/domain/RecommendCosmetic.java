package com.projectCosmetic.testType.recommend.domain;


import com.projectCosmetic.testType.cosmeticIngredient.domain.Cosmetic;
import com.projectCosmetic.testType.cosmeticIngredient.domain.Effect;
import jakarta.persistence.*;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Getter
@NoArgsConstructor
@Table(uniqueConstraints = @UniqueConstraint(columnNames = {"cosmetic_id", "effect"}))
public class RecommendCosmetic {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "cosmetic_id")
    private Cosmetic cosmetic;

    @Enumerated(EnumType.STRING)
    private Effect effect;

    @Builder
    public RecommendCosmetic(Cosmetic cosmetic, Effect effect) {
        this.cosmetic = cosmetic;
        this.effect = effect;
    }

    public static RecommendCosmetic of(Cosmetic cosmetic, Effect effect) {
        return RecommendCosmetic.builder()
                .cosmetic(cosmetic)
                .effect(effect)
                .build();
    }
}
