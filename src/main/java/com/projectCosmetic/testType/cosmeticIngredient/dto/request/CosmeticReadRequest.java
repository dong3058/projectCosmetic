package com.projectCosmetic.testType.cosmeticIngredient.dto.request;

import com.projectCosmetic.testType.util.Country;
import com.projectCosmetic.testType.util.aop.extension.LangExtension;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class CosmeticReadRequest implements LangExtension {

    private Country country;

    @Override
    public void settingLanguage(Country country) {
        this.country = country;
    }
}
