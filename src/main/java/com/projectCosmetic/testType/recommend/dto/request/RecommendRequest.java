package com.projectCosmetic.testType.recommend.dto.request;

import com.projectCosmetic.testType.util.Country;
import com.projectCosmetic.testType.util.aop.extension.LangExtension;
import lombok.Getter;
@Getter
public class RecommendRequest implements LangExtension {
    private Country country;
    @Override
    public void settingLanguage(Country country) {
        this.country=country;
    }
}
