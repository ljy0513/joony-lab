package com.study.deploy.test;


import com.study.deploy.member.repo.MemberRepository;
import com.study.deploy.member.service.AdminOnlyService;
import com.study.deploy.security.CustomUserDetails;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequiredArgsConstructor
public class PublicCheckController {

    private final MemberRepository memberRepository;

    private final AdminOnlyService adminOnlyService;

    @GetMapping("/public/members")
    public List<String> members() {
        // 비밀번호는 절대 노출하지 않음
        return memberRepository.findAll().stream()
                .map(m -> m.getUsername() + " / " + m.getRole())
                .toList();
    }


    @GetMapping("/whoami")
    // 현재 로그인된 사용자 정보를 확인하기 위한 테스트 API
    public Map<String, Object> whoami() {

        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        // ThreadLocal(SecurityContextHolder)에서 Authentication 조회

        Map<String, Object> result = new HashMap<>();
        // 응답 데이터 담을 Map 생성

        result.put("name", authentication.getName());
        // 사용자 이름(username)

        result.put("authorities", authentication.getAuthorities().toString());
        // 권한 목록 문자열

        result.put("authenticated", authentication.isAuthenticated());
        // 인증 여부

        result.put("principalClass",
                authentication.getPrincipal().getClass().getName());
        // principal 객체 타입(CustomUserDetails인지 확인용)

        return result;
        // JSON 응답 반환
    }


    @GetMapping("/user/hello") // authenticated() 테스트용
    public String userHello() {
        return "USER AREA OK";
    }

    @GetMapping("/admin/hello") // hasRole("ADMIN") 테스트용
    public String adminHello() {
        return "ADMIN AREA OK";
    }

    @GetMapping("/user/service-test")
    public String userServiceTest() {
        return adminOnlyService.adminLogic();
    }

    @GetMapping("/me")
    public String me(@AuthenticationPrincipal CustomUserDetails me) {
        return "id=" + me.getId() + ", username=" + me.getUsername() + ", role=" + me.getRole();
    }
}