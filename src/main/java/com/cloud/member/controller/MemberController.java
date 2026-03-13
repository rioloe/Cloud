package com.cloud.member.controller;

import com.cloud.member.dto.MemberRequest;
import com.cloud.member.dto.MemberResponse;
import com.cloud.member.service.MemberService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.net.URL;

@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping("/api/members")
public class MemberController {
    private final MemberService memberService;

    @PostMapping
    public ResponseEntity<MemberResponse> saveMember(@RequestBody MemberRequest request){
        MemberResponse response = new MemberResponse(
                memberService.saveMember(request.getName(), request.getAge(), request.getMbti())
        );
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<MemberResponse> getMember(@PathVariable Long id){
        MemberResponse response = new MemberResponse(memberService.getMember(id));
        return ResponseEntity.ok(response);
    }

    @PostMapping("/{id}/profile-image")
    public ResponseEntity<Void> uploadProfileImage(
            @PathVariable Long id,
            @RequestParam("file") MultipartFile file) {
        memberService.uploadProfileImage(id, file);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/{id}/profile-image")
    public ResponseEntity<String> getProfileImageUrl(@PathVariable Long id) {
        URL url = memberService.getProfileImageUrl(id);
        return ResponseEntity.ok(url.toString());
    }
}