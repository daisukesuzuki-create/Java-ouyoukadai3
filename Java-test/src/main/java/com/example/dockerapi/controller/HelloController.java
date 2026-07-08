package com.example.dockerapi.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.dockerapi.service.UserService;

@RestController
public class HelloController {

    private final UserService userService;

    public HelloController(UserService userService){
        this.userService = userService;
    }

    @GetMapping("/hello")
    public String sayHello() {
        return "Hello, Docker World!";
    }

    @GetMapping("/hoge")
    public String sayHoge() {
        return "hogehogehoge";
    }

    @GetMapping("/check-db")
    public String checkDbConnection() {
        return userService.checkDb();
    }
}