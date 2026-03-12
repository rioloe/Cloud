package com.cloud.member.controller;

import com.cloud.member.dto.MemberRequest;
import com.cloud.member.dto.MemberResponse;
import com.cloud.member.service.MemberService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping("/api/members")
public class MemberController {
    private final MemberService memberService;

    @PostMapping
    public ResponseEntity<MemberResponse> saveMember(@RequestBody MemberRequest request){
        log.info("[API - LOG] POST /api/members 요청");
        MemberResponse response = new MemberResponse(
                memberService.saveMember(request.getName(), request.getAge(), request.getMbti())
        );
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<MemberResponse> getMember(@PathVariable Long id){
        log.info("[API - LOG] GET /api/members/{} 요청 ", id);
        MemberResponse response = new MemberResponse(memberService.getMember(id));
        return ResponseEntity.ok(response);
    }
}
