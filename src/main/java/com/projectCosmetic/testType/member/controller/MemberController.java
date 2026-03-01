package com.projectCosmetic.testType.member.controller;

import com.projectCosmetic.testType.member.dto.request.MemberCreateRequest;
import com.projectCosmetic.testType.member.dto.request.MemberUpdateRequest;
import com.projectCosmetic.testType.member.dto.response.MemberResponse;
import com.projectCosmetic.testType.member.service.MemberService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/member")
public class MemberController {

    private final MemberService memberService;

    @PostMapping("/request/signUp")
    public ResponseEntity<MemberResponse> create(@RequestBody @Valid MemberCreateRequest request) {
        return ResponseEntity.ok(memberService.create(request));
    }

    @GetMapping("/me")
    public ResponseEntity<MemberResponse> readMe() {
        return ResponseEntity.ok(memberService.readMe());
    }

    @GetMapping("/{id}")
    public ResponseEntity<MemberResponse> read(@PathVariable Long id) {
        return ResponseEntity.ok(memberService.read(id));
    }

    @PutMapping("/update")
    public ResponseEntity<MemberResponse> update(@RequestBody @Valid MemberUpdateRequest request) {
        return ResponseEntity.ok(memberService.update(request));
    }

    @DeleteMapping("/delete")
    public ResponseEntity<Void> delete() {
        memberService.delete();
        return ResponseEntity.noContent().build();
    }
}
