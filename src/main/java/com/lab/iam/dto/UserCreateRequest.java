package com.lab.iam.dto;

import com.lab.iam.enums.Gender;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;
import java.time.LocalDate;

@Data
public class UserCreateRequest {

    @NotBlank
    @Email
    private String email;

    @NotBlank
    private String phoneNumber;

    @NotBlank
    private String fullName;

    private String identityNumber;

    private Gender gender;

    private Integer age;

    private String address;

    private LocalDate dateOfBirth;

    @NotBlank
    @Size(min = 8)
    private String password;
}
