package com.example.DynamicQueryDemo.controller;

import com.example.DynamicQueryDemo.entity.User;
import com.example.DynamicQueryDemo.entity.dto.request.user.UserCreateRequest;
import com.example.DynamicQueryDemo.entity.dto.response.user.UserCreateResponse;
import com.example.DynamicQueryDemo.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/user")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @GetMapping("/{id}")
    public List<User> getUser(@PathVariable Long id,
                              @RequestParam String name){
        return userService.getUser(id, name);
    }

    @PostMapping
    public UserCreateResponse saveUser(@RequestBody UserCreateRequest userRequest){
        return userService.saveUser(userRequest);
    }
}
