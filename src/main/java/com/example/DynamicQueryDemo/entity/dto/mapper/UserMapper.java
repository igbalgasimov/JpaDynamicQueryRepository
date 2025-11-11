package com.example.DynamicQueryDemo.entity.dto.mapper;

import com.example.DynamicQueryDemo.entity.User;
import com.example.DynamicQueryDemo.entity.dto.request.user.UserCreateRequest;
import com.example.DynamicQueryDemo.entity.dto.response.user.UserCreateResponse;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UserMapper {
    User toEntity(UserCreateRequest dto);
    UserCreateResponse toDto(User user);
}

