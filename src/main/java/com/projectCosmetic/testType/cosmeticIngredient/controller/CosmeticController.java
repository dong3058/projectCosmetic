package com.projectCosmetic.testType.cosmeticIngredient.controller;

import com.projectCosmetic.testType.cosmeticIngredient.dto.request.CosmeticCreateRequest;
import com.projectCosmetic.testType.cosmeticIngredient.dto.request.CosmeticPageRequest;
import com.projectCosmetic.testType.cosmeticIngredient.dto.request.CosmeticReadRequest;
import com.projectCosmetic.testType.cosmeticIngredient.dto.request.CosmeticUpdateRequest;
import com.projectCosmetic.testType.cosmeticIngredient.dto.response.CosmeticResponse;
import com.projectCosmetic.testType.cosmeticIngredient.service.CosmeticService;
import com.projectCosmetic.testType.util.LanguageAnnotation;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/cosmetic")
@RequiredArgsConstructor
public class CosmeticController {

    private final CosmeticService cosmeticService;

    @PostMapping
    public ResponseEntity<CosmeticResponse> create(@RequestBody @Valid CosmeticCreateRequest request) {
        return ResponseEntity.ok(cosmeticService.create(request));
    }

    @LanguageAnnotation
    @GetMapping("/{id}")
    public ResponseEntity<CosmeticResponse> readOne(@PathVariable Long id,@RequestBody CosmeticReadRequest request) {
        return ResponseEntity.ok(cosmeticService.readOne(id, request));
    }

    @LanguageAnnotation
    @GetMapping
    public ResponseEntity<Page<CosmeticResponse>> readAll(@ModelAttribute CosmeticPageRequest request) {
        return ResponseEntity.ok(cosmeticService.readAll(request));
    }

    @PutMapping("/{id}")
    public ResponseEntity<CosmeticResponse> update(@PathVariable Long id,
                                                   @RequestBody CosmeticUpdateRequest request) {
        return ResponseEntity.ok(cosmeticService.update(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        cosmeticService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
