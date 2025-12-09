package com.korit.korit_gov_project_backend_mini.dto.account;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class ChangePasswordReqDto {
    private Integer userId;
    private String password;
    private String newPassword;
}