package com.study.deploy.test;


import com.study.deploy.member.repo.MemberRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class PublicCheckController {

    private final MemberRepository memberRepository;

    @GetMapping("/public/members")
    public List<String> members() {
        // 비밀번호는 절대 노출하지 않음
        return memberRepository.findAll().stream()
                .map(m -> m.getUsername() + " / " + m.getRole())
                .toList();
    }
}