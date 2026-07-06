package com.example.dockerapi.repository;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.Map;

@Repository
public class UserRepository {

    private final JdbcTemplate jdbcTemplate;

    public UserRepository(JdbcTemplate jdbcTemplate){
        this.jdbcTemplate = jdbcTemplate;
    }

    public void checkConnection(){
        jdbcTemplate.queryForObject("SELECT 1", Integer.class);
    }

    //要件１：GET
    public Map<String, Object> findById(int userId){
        String sql = "SELECT id, name, email FROM users WHERE id = ?";
        return jdbcTemplate.queryForMap(sql, userId);
    }

    //要件２：POST
    public int insert(String name, String email){
        String sql = "INSERT INTO users (name, email) VALUES (?, ?)";
        jdbcTemplate.update(sql, name, email);

        return jdbcTemplate.queryForObject(
                "SELECT LAST_INSERT_ID()",
                Integer.class
        );
    }

    //要件３：PUT
    public int update(int userId, String name, String email){
        String sql = "UPDATE users SET name = ?, email = ? WHERE id = ?";
        return jdbcTemplate.update(sql, name, email, userId);
    }

    //要件４：DELETE
    public int delete(int userId){
        String sql = "DELETE FROM users WHERE id = ?";
        return jdbcTemplate.update(sql, userId);
    }
}