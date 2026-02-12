package com.study.deploy.security;

import com.study.deploy.member.domain.Role;
import org.springframework.security.authentication.AnonymousAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

/**
 * 현재 인증된 회원(사용자) 정보를 편리하게 조회하기 위한 유틸리티 클래스
 *
 * SecurityContextHolder에서 Authentication 객체를 꺼내어
 * CustomUserDetails로 변환 후 반환하는 기능을 제공
 * */
@Component
public class MemberAccessor {

    public CustomUserDetails getCurrentMember() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();

        // 인증된 Authentication 이 없음
        if (auth == null || !auth.isAuthenticated() || auth instanceof AnonymousAuthenticationToken) {
            throw new UnauthenticatedException("로그인이 필요합니다.");
        }

        Object principal = auth.getPrincipal();
        if (!(principal instanceof CustomUserDetails cud)) {
            throw new IllegalStateException("로그인 정보가 올바르지 않습니다. " + principal);
        }

        return cud;
    }

    public Long id() { return getCurrentMember().getId(); }
    public String username() { return getCurrentMember().getUsername(); }
    public Role role() { return getCurrentMember().getRole(); }
}
