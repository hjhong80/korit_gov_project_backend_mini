package com.korit.korit_gov_project_backend_mini.controller.admin;

import com.korit.korit_gov_project_backend_mini.security.model.PrincipalUser;
import com.korit.korit_gov_project_backend_mini.service.ManageService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/admin/manage")
@RequiredArgsConstructor
public class ManageController {
    private final ManageService manageService;

    @GetMapping("/all")
    public ResponseEntity<?> getUserList(@AuthenticationPrincipal PrincipalUser principalUser) {
        return ResponseEntity.ok(manageService.getUserList(principalUser));
    }
}
