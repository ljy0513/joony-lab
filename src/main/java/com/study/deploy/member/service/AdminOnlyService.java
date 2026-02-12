package com.study.deploy.member.service;

import com.study.deploy.security.MemberAccessor;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AdminOnlyService {

    private final MemberAccessor memberAccessor;

    @PreAuthorize("hasRole('ADMIN')")
    public String adminLogic() {
        return "ADMIN SERVICE LOGIC OK";
    }



}

