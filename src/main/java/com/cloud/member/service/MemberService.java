package com.cloud.member.service;

import com.cloud.member.entity.Member;
import com.cloud.member.repository.MemberRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Slf4j
@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class MemberService {

    private final MemberRepository memberRepository;

    @Transactional
    public Member saveMember(String name, int age, String mbti) {
        Member member = new Member(name, age, mbti);
        return memberRepository.save(member);
    }

    public Member getMember(Long id) {
        return memberRepository.findById(id)
                .orElseThrow(() -> {
                    RuntimeException e = new RuntimeException("존재하지 않는 팀원입니다. id: " + id);
                    return e;
                });
    }
}