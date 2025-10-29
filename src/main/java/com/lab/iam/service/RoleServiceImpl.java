package com.lab.iam.service;

import com.lab.iam.dto.RoleCreateRequest;
import com.lab.iam.dto.RoleResponse;
import com.lab.iam.dto.RoleUpdateRequest;
import com.lab.iam.entity.Role;
import com.lab.iam.exception.ResourceNotFoundException;
import com.lab.iam.mapper.RoleMapper;
import com.lab.iam.repository.RoleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class RoleServiceImpl implements RoleService {

    private final RoleRepository roleRepository;
    private final RoleMapper roleMapper;
    private final EventLogService eventLogService;

    @Autowired
    public RoleServiceImpl(RoleRepository roleRepository, RoleMapper roleMapper, EventLogService eventLogService) {
        this.roleRepository = roleRepository;
        this.roleMapper = roleMapper;
        this.eventLogService = eventLogService;
    }

    @Override
    public RoleResponse createRole(RoleCreateRequest roleCreateRequest) {
        if (roleRepository.existsByRoleCode(roleCreateRequest.getRoleCode())) {
            throw new IllegalArgumentException("Role code already exists");
        }
        Role role = roleMapper.toRole(roleCreateRequest);
        Role savedRole = roleRepository.save(role);
        eventLogService.createLog("Role created: " + savedRole.getRoleName(), null);
        return roleMapper.toRoleResponse(savedRole);
    }

    @Override
    public List<RoleResponse> getAllRoles() {
        return roleRepository.findAll().stream()
                .map(roleMapper::toRoleResponse)
                .collect(Collectors.toList());
    }

    @Override
    public RoleResponse getRoleById(UUID id) {
        Role role = roleRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Role not found with id: " + id));
        return roleMapper.toRoleResponse(role);
    }

    @Override
    public RoleResponse updateRole(UUID id, RoleUpdateRequest roleUpdateRequest) {
        Role role = roleRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Role not found with id: " + id));
        roleMapper.updateRoleFromDto(roleUpdateRequest, role);
        Role updatedRole = roleRepository.save(role);
        eventLogService.createLog("Role updated: " + updatedRole.getRoleName(), null);
        return roleMapper.toRoleResponse(updatedRole);
    }

    @Override
    public void deleteRole(UUID id) {
        Role role = roleRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Role not found with id: " + id));
        roleRepository.deleteById(id);
        eventLogService.createLog("Role deleted: " + role.getRoleName(), null);
    }
}
