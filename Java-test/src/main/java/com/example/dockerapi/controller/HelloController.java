package com.example.dockerapi.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import java.util.Map;

@RestController
@RequestMapping("/api")
public class HelloController {

    @Autowired
    private JdbcTemplate jdbcTemplate;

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
        try {
            jdbcTemplate.queryForObject("SELECT 1", Integer.class); // MySQLへの接続確認
            return "Database connection is successful!";
        } catch (Exception e) {
            return "Database connection failed!";
        }
    }

    // 要件1
    @GetMapping("/users/{userId}")
    public Map<String, Object> getUser(@PathVariable int userId) {
        String sql = "SELECT id, name, email FROM users WHERE id = ?";
        try {
            return jdbcTemplate.queryForMap(sql, userId);
        } catch (Exception e) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "User not found: " + userId);
        }
    }

    // 要件2：POST通信をしたとき新たにデータが追加
    @PostMapping("/users")
    public Map<String, Object> createMap(@RequestBody Map<String, String> body) {
        String name = body.get("name");
        String email = body.get("email");

        String sql = "INSERT INTO users (name, email) VALUES (?,?)";
        jdbcTemplate.update(sql,name,email);

        Integer id = jdbcTemplate.queryForObject(
                "SELECT LAST_INSERT_ID()",
                Integer.class);

        return Map.of(
                "id", id,
                "name", name,
                "email", email);
    }

    // 要件3
    @PutMapping("/users/{userId}")
    public Map<String, Object> updateUser(
            @PathVariable int userId,
            @RequestBody Map<String, String> body){
        String name = body.get("name");
        String email = body.get("email");
        String sql = "UPDATE users SET name = ?, email = ? WHERE id = ?";
        int updated = jdbcTemplate.update(sql, name, email, userId);
        if(updated == 0){
            throw new ResponseStatusException(
                HttpStatus.NOT_FOUND,
                "User not found" + userId
            );
    }
    return Map.of(
        "id", userId,
        "name", name,
        "email", email
    );
            }

        //要件4:DELETE
        @DeleteMapping("/users/{userId}")
        public Map<String, String> deleteUser(@PathVariable int userId){
            String sql = "DELETE FROM users WHERE id = ?";
            int deleted = jdbcTemplate.update(sql, userId);
            if(deleted==0){
                throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "User not found" + userId
                );
            }
            return Map.of(
                "message", "User deleted successfully"
            );
        }
    }