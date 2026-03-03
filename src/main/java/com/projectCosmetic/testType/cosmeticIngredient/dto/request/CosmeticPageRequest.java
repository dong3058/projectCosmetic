package com.projectCosmetic.testType.cosmeticIngredient.dto.request;

import com.projectCosmetic.testType.util.Country;
import com.projectCosmetic.testType.util.aop.extension.LangExtension;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;

@Getter
@Setter
@NoArgsConstructor
public class CosmeticPageRequest implements LangExtension {

    private int page = 0;
    private int size = 20;
    private String sort = "id";
    private Sort.Direction direction = Sort.Direction.DESC;
    private Country country;

    public Pageable toPageable() {
        return PageRequest.of(page, size, Sort.by(direction, sort));
    }

    @Override
    public void settingLanguage(Country country) {
        this.country = country;
    }
}
