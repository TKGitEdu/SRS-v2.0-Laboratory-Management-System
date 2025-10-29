package com.lab.iam.dto;

import lombok.Data;
import java.util.Set;

@Data
public class RoleUpdateRequest {

    private String roleName;

    private String description;

    private Set<String> privileges;
}
