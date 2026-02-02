package com.study.deploy.member.domain;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED) // JPA 전용
@AllArgsConstructor(access = AccessLevel.PRIVATE)  // Builder 전용
@Builder
public class Member {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 50)
    private String username;

    /**
     * BCrypt 해시 저장 (ex: $2a$10$....)
     * 절대 평문 저장하지 말 것
     */
    @Column(nullable = false, length = 100)
    private String password;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private Role role;

    public static Member create(String username, String encodedPassword, Role role) {
        return Member.builder()
                .username(username)
                .password(encodedPassword)
                .role(role)
                .build();
    }
}
