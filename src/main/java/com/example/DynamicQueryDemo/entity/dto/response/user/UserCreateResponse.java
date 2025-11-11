package com.example.DynamicQueryDemo.entity.dto.response.user;

public record UserCreateResponse(
        Long id,
        String userName,
        String password
)
{}
