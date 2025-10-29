package com.lab.iam.dto;

import lombok.Data;
import java.util.Set;
import java.util.UUID;

@Data
public class RoleResponse {

    private UUID id;
    private String roleName;
    private String roleCode;
    private String description;
    private Set<String> privileges;
}
