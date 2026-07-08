package com.example.dockerapi.controller;

import org.springframework.web.bind.annotation.*;

import com.example.dto.CreateUserRequest;
import com.example.dto.UpdateUserRequest;
import com.example.dto.UserDto;
import com.example.dockerapi.service.UserService;

@RestController
@RequestMapping("/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService){
        this.userService = userService;
    }

    // ユーザー取得
    @GetMapping("/{userId}")
    public UserDto getUser(@PathVariable int userId) {
        return userService.getUser(userId);
    }

    // ユーザー作成
    @PostMapping
    public UserDto createUser(@RequestBody CreateUserRequest request) {
        return userService.createUser(request);
    }

    // ユーザー更新
    @PutMapping("/{userId}")
    public UserDto updateUser(
            @PathVariable int userId,
            @RequestBody UpdateUserRequest request) {
        return userService.updateUser(userId, request);
    }

    // ユーザー削除
    @DeleteMapping("/{userId}")
    public String deleteUser(@PathVariable int userId) {
        return userService.deleteUser(userId);
    }
}