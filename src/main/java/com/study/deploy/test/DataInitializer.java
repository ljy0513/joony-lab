package com.study.deploy.test;


import com.study.deploy.member.domain.Member;
import com.study.deploy.member.domain.Role;
import com.study.deploy.member.repo.MemberRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

    private final MemberRepository memberRepository;

    @Override
    public void run(String... args) {
        // 지금 단계에서는 PasswordEncoder 빈을 아직 안 만들 거라서, 로컬로 BCrypt를 사용
        BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

        if (!memberRepository.existsByUsername("user")) {
            memberRepository.save(Member.create("user", encoder.encode("1234"), Role.USER));
        }

        if (!memberRepository.existsByUsername("admin")) {
            memberRepository.save(Member.create("admin", encoder.encode("1234"), Role.ADMIN));
        }
    }
}