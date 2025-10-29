package com.lab.iam.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import java.util.Set;

@Data
public class RoleCreateRequest {

    @NotBlank
    private String roleName;

    @NotBlank
    private String roleCode;

    private String description;

    private Set<String> privileges;
}
