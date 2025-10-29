package com.lab.iam.mapper;

import com.lab.iam.dto.UserCreateRequest;
import com.lab.iam.dto.UserResponse;
import com.lab.iam.dto.UserUpdateRequest;
import com.lab.iam.entity.User;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface UserMapper {
    User toUser(UserCreateRequest userCreateRequest);
    UserResponse toUserResponse(User user);
    void updateUserFromDto(UserUpdateRequest userUpdateRequest, @MappingTarget User user);
}
