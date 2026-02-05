package com.study.deploy.member.service;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;

@Service
public class AdminOnlyService {

    @PreAuthorize("hasRole('ADMIN')")
    public String adminLogic() {
        return "ADMIN SERVICE LOGIC OK";
    }
}
