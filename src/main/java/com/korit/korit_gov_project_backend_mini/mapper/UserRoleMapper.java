package com.korit.korit_gov_project_backend_mini.mapper;

import com.korit.korit_gov_project_backend_mini.entity.UserRole;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface UserRoleMapper {
    int addUserRole(UserRole userRole);
    int updateUserRole(UserRole userRole);
}