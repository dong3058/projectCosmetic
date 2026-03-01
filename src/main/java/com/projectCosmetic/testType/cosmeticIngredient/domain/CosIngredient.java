package com.projectCosmetic.testType.cosmeticIngredient.domain;


import jakarta.persistence.*;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Entity
@Getter
@NoArgsConstructor
@Table(uniqueConstraints =  @UniqueConstraint(columnNames = {"cosmeticId", "ingredientId"}))
public class CosIngredient {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;
    private Long cosmeticId;
    private UUID ingredientId;
    @Column(name = "ingredient_order")
    private Long order;

    @Builder
    public CosIngredient(Long cosmeticId, UUID ingredientId, Long order) {
        this.cosmeticId = cosmeticId;
        this.ingredientId = ingredientId;
        this.order = order;
    }
}
