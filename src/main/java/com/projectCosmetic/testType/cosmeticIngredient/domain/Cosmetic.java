package com.projectCosmetic.testType.cosmeticIngredient.domain;

import com.projectCosmetic.testType.util.BaseTime;
import jakarta.persistence.*;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Getter
@NoArgsConstructor
public class Cosmetic extends BaseTime {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;
    private String koreanName;
    private String engName;
    @Enumerated(EnumType.STRING)
    private Category category;
    private String company;

    @Builder
    public Cosmetic(String koreanName, String engName, Category category, String company) {
        this.koreanName = koreanName;
        this.engName = engName;
        this.category = category;
        this.company = company;
    }

    public void updateKoreanName(String koreanName) { this.koreanName = koreanName; }
    public void updateEngName(String engName) { this.engName = engName; }
    public void updateCategory(Category category) { this.category = category; }
    public void updateCompany(String company) { this.company = company; }
}
