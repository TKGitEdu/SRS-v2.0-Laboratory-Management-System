package com.lab.iam.mapper;

import com.lab.iam.dto.RoleCreateRequest;
import com.lab.iam.dto.RoleResponse;
import com.lab.iam.dto.RoleUpdateRequest;
import com.lab.iam.entity.Role;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface RoleMapper {
    Role toRole(RoleCreateRequest roleCreateRequest);
    RoleResponse toRoleResponse(Role role);
    void updateRoleFromDto(RoleUpdateRequest roleUpdateRequest, @MappingTarget Role role);
}
