package com.chris.user_api_refresher.controller;

import com.chris.user_api_refresher.dto.CreateUserRequest;
import com.chris.user_api_refresher.dto.UserResponse;
import com.chris.user_api_refresher.model.User;
import com.chris.user_api_refresher.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("api/v1/users")
@RequiredArgsConstructor
public class UserController {
    private final UserService service;

    @GetMapping
    public List<UserResponse> getAll(){
        return service.findAll().stream().map(UserResponse::from).collect(Collectors.toList());
    }

    @GetMapping("/{id}")
    public UserResponse getById(@PathVariable Long id ){
        return UserResponse.from(service.getUserById(id));
    }

    @PostMapping
    public UserResponse createUser(@RequestBody CreateUserRequest request) {
        return UserResponse.from(service.create(request));
    }
}