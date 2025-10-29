package com.lab.iam.service;

import com.lab.iam.dto.RoleCreateRequest;
import com.lab.iam.dto.RoleResponse;
import com.lab.iam.dto.RoleUpdateRequest;

import java.util.List;
import java.util.UUID;

public interface RoleService {
    RoleResponse createRole(RoleCreateRequest roleCreateRequest);
    List<RoleResponse> getAllRoles();
    RoleResponse getRoleById(UUID id);
    RoleResponse updateRole(UUID id, RoleUpdateRequest roleUpdateRequest);
    void deleteRole(UUID id);
}
