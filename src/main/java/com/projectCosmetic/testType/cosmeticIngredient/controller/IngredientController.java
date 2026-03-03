package com.projectCosmetic.testType.cosmeticIngredient.controller;

import com.projectCosmetic.testType.cosmeticIngredient.dto.request.IngredientCreateRequest;
import com.projectCosmetic.testType.cosmeticIngredient.dto.request.IngredientUpdateRequest;
import com.projectCosmetic.testType.cosmeticIngredient.dto.response.IngredientResponse;
import com.projectCosmetic.testType.cosmeticIngredient.service.IngredientService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/ingredient")
@RequiredArgsConstructor
public class IngredientController {

    private final IngredientService ingredientService;

    @PostMapping("/admin/create")
    public ResponseEntity<IngredientResponse> create(@RequestBody @Valid IngredientCreateRequest request) {
        return ResponseEntity.ok(ingredientService.create(request));
    }

    @GetMapping
    public ResponseEntity<Page<IngredientResponse>> readAll(
            @PageableDefault(size = 20, sort = "id", direction = Sort.Direction.DESC) Pageable pageable) {
        return ResponseEntity.ok(ingredientService.readAll(pageable));
    }

    @PutMapping("/admin/update/{id}")
    public ResponseEntity<IngredientResponse> update(@PathVariable Long id,
                                                     @RequestBody IngredientUpdateRequest request) {
        return ResponseEntity.ok(ingredientService.update(id, request));
    }

    @DeleteMapping("/admin/delete/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        ingredientService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
