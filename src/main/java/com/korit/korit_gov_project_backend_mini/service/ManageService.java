package com.korit.korit_gov_project_backend_mini.service;

import com.korit.korit_gov_project_backend_mini.dto.ApiRespDto;
import com.korit.korit_gov_project_backend_mini.repository.UserRepository;
import com.korit.korit_gov_project_backend_mini.security.model.PrincipalUser;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@RequiredArgsConstructor
@Service
public class ManageService {
    private final UserRepository userRepository;

    public ApiRespDto<?> getUserList(PrincipalUser principalUser) {
        if(principalUser.getUserRoles().stream().noneMatch(userRole -> userRole.getUserRoleId() == 1)) {
            return new ApiRespDto<>("failed", "권한 없음", null);
        }
        return new ApiRespDto<>("success","회원 정보 전체 조회 완료", userRepository.getUserList());
    }
}
