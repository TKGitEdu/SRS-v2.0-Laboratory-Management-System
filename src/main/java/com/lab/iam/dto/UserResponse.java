package com.lab.iam.dto;

import com.lab.iam.enums.Gender;
import com.lab.iam.enums.UserStatus;
import lombok.Data;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Set;
import java.util.UUID;

@Data
public class UserResponse {

    private UUID id;
    private String email;
    private String phoneNumber;
    private String fullName;
    private String identityNumber;
    private Gender gender;
    private Integer age;
    private String address;
    private LocalDate dateOfBirth;
    private UserStatus status;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private Set<RoleResponse> roles;
}
