package com.cloud.member.service;

import com.cloud.member.entity.Member;
import com.cloud.member.repository.MemberRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class MemberService {

    private final MemberRepository memberRepository;

    public Member saveMember(String name, int age, String mbti) {
        log.info("[API - LOG] 팀원 저장 요청 - name: {}, age: {}, mbti: {}", name, age, mbti);
        Member member = new Member(name, age, mbti);
        return memberRepository.save(member);
    }

    public Member getMember(Long id) {
        log.info("[API - LOG] 팀원 조회 요청 - id: {}", id);
        return memberRepository.findById(id)
                .orElseThrow(() -> {
                    RuntimeException e = new RuntimeException("존재하지 않는 팀원입니다. id: " + id);
                    log.error("[API - LOG] 팀원 조회 실패 - id: {}", id, e);
                    return e;
                });
    }
}