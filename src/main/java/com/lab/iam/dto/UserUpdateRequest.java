package com.lab.iam.dto;

import com.lab.iam.enums.Gender;
import lombok.Data;
import java.time.LocalDate;

@Data
public class UserUpdateRequest {

    private String phoneNumber;

    private String fullName;

    private Gender gender;

    private Integer age;

    private String address;

    private LocalDate dateOfBirth;
}
