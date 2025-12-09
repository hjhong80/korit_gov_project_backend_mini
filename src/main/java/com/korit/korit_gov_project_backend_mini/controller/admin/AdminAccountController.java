package com.korit.korit_gov_project_backend_mini.controller.admin;

import com.korit.korit_gov_project_backend_mini.dto.account.ChangePasswordReqDto;
import com.korit.korit_gov_project_backend_mini.dto.account.ChangeUsernameReqDto;
import com.korit.korit_gov_project_backend_mini.security.model.PrincipalUser;
import com.korit.korit_gov_project_backend_mini.service.AccountService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/admin/account")
@RequiredArgsConstructor
public class AdminAccountController {
    private final AccountService AccountService;

    @PostMapping("/change/password")
    public ResponseEntity<?> changePassword(@RequestBody ChangePasswordReqDto changePasswordReqDto, @AuthenticationPrincipal PrincipalUser principalUser) {
        return ResponseEntity.ok(AccountService.changePassword(changePasswordReqDto, principalUser));
    }

    @PostMapping("/change/username")
    public ResponseEntity<?> changeUsername(@RequestBody ChangeUsernameReqDto changeUsernameReqDto, @AuthenticationPrincipal PrincipalUser principalUser) {
        return ResponseEntity.ok(AccountService.changeUsername(changeUsernameReqDto, principalUser));
    }
}
