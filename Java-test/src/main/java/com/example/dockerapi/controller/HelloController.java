package com.example.dockerapi.controller;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.dockerapi.service.UserService;

import java.util.Map;

@RestController
@RequestMapping("")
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

    // 要件1
    @GetMapping("/users/{userId}")
    public Map<String, Object> getUser(@PathVariable int userId) {
        return userService.getUser(userId);
    }

    // 要件2
    @PostMapping("/users")
    public Map<String, Object> createUser(@RequestBody Map<String, String> body) {
        return userService.createUser(body);
    }

    // 要件3
    @PutMapping("/users/{userId}")
    public Map<String, Object> updateUser(
            @PathVariable int userId,
            @RequestBody Map<String, String> body) {
        return userService.updateUser(userId, body);
    }

    // 要件4
    @DeleteMapping("/users/{userId}")
    public Map<String, String> deleteUser(@PathVariable int userId) {
        return userService.deleteUser(userId);
    }
}