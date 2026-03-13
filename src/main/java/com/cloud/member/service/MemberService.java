package com.cloud.member.service;

import com.cloud.member.entity.Member;
import com.cloud.member.repository.MemberRepository;
import com.cloud.s3.S3Service;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.net.URL;

@Slf4j
@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class MemberService {

    private final MemberRepository memberRepository;
    private final S3Service s3Service;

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

    @Transactional
    public void uploadProfileImage(Long id, MultipartFile file) {
        Member member = getMember(id);
        String key = s3Service.upload(file);
        member.updateProfileImageUrl(key);
    }

    public URL getProfileImageUrl(Long id) {
        Member member = getMember(id);
        String key = member.getProfileImageUrl();
        if (key == null) {
            throw new RuntimeException("프로필 이미지가 없습니다. id: " + id);
        }
        return s3Service.getPresignedUrl(key);
    }
}