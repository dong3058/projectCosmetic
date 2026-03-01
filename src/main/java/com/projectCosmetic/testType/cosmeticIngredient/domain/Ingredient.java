package com.projectCosmetic.testType.cosmeticIngredient.domain;


import jakarta.persistence.*;
import jdk.jfr.Enabled;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Entity
@NoArgsConstructor
@Getter
@Table(uniqueConstraints = @UniqueConstraint(columnNames = {"ingredientId", "effect"}))
public class Ingredient {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private UUID ingredientId;
    private String koreanName;
    private String engName;
    @Enumerated(EnumType.STRING)
    private Effect effect;

    @Builder
    public Ingredient(UUID ingredientId, String koreanName, String engName, Effect effect) {
        this.ingredientId = ingredientId;
        this.koreanName = koreanName;
        this.engName = engName;
        this.effect = effect;
    }

    public void updateKoreanName(String koreanName) { this.koreanName = koreanName; }
    public void updateEngName(String engName) { this.engName = engName; }
    public void updateEffect(Effect effect) { this.effect = effect; }
}
