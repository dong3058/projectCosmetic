package com.projectCosmetic.testType.cosmeticIngredient.controller;

import com.projectCosmetic.testType.cosmeticIngredient.dto.request.CosmeticCreateRequest;
import com.projectCosmetic.testType.cosmeticIngredient.dto.response.CosmeticResponse;
import com.projectCosmetic.testType.cosmeticIngredient.service.CosmeticService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/product")
@RequiredArgsConstructor
public class ProductController {

    private final CosmeticService cosmeticService;

    @PostMapping
    public ResponseEntity<CosmeticResponse> create(@RequestBody @Valid CosmeticCreateRequest request) {
        return ResponseEntity.ok(cosmeticService.create(request));
    }
}
