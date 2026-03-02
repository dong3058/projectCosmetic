package com.projectCosmetic.testType.personalInfo.controller;

import com.projectCosmetic.testType.personalInfo.dto.request.PersonalInfoCreateRequest;
import com.projectCosmetic.testType.personalInfo.dto.request.PersonalInfoUpdateRequest;
import com.projectCosmetic.testType.personalInfo.dto.response.PersonalInfoResponse;
import com.projectCosmetic.testType.personalInfo.service.PersonalInfoService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/personal-info")
public class PersonalInfoController {

    private final PersonalInfoService personalInfoService;

    @PostMapping
    public ResponseEntity<List<PersonalInfoResponse>> create(
            @RequestBody(required = false) PersonalInfoCreateRequest request) {
        if (request == null) {
            request = new PersonalInfoCreateRequest();
        }
        return ResponseEntity.ok(personalInfoService.create(request));
    }

    @PutMapping
    public ResponseEntity<List<PersonalInfoResponse>> update(
            @RequestBody PersonalInfoUpdateRequest request) {
        return ResponseEntity.ok(personalInfoService.update(request));
    }

    @GetMapping
    public ResponseEntity<List<PersonalInfoResponse>> readMyPersonalInfo() {
        return ResponseEntity.ok(personalInfoService.readMyPersonalInfo());
    }
}
