package com.example.DynamicQueryDemo.entity.dto.request.user;

import lombok.Data;

@Data
public class UserCreateRequest {
    private String userName;
    private String password;
}
