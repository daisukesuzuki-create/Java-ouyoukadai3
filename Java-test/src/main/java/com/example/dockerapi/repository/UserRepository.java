package com.example.dockerapi.repository;

import com.example.dto.UserDto;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;

import java.sql.PreparedStatement;
import java.sql.Statement;

@Repository
public class UserRepository {

    private final JdbcTemplate jdbcTemplate;

    public UserRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    // DB接続確認
    public void checkConnection() {
        jdbcTemplate.queryForObject("SELECT 1", Integer.class);
    }

    // GET
    public UserDto findById(int userId) {
        String sql = "SELECT id, name, email FROM users WHERE id = ?";

        return jdbcTemplate.queryForObject(
                sql,
                (rs, rowNum) -> new UserDto(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("email")
                ),
                userId
        );
    }

    // POST
    public int insert(String name, String email) {
        KeyHolder keyHolder = new GeneratedKeyHolder();

        jdbcTemplate.update(connection -> {
            PreparedStatement ps = connection.prepareStatement(
                    "INSERT INTO users (name, email) VALUES (?, ?)",
                    Statement.RETURN_GENERATED_KEYS
            );
            ps.setString(1, name);
            ps.setString(2, email);
            return ps;
        }, keyHolder);

        return keyHolder.getKey().intValue();
    }

    // PUT
    public int update(int userId, String name, String email) {
        String sql = "UPDATE users SET name = ?, email = ? WHERE id = ?";
        return jdbcTemplate.update(sql, name, email, userId);
    }

    // DELETE
    public int delete(int userId) {
        String sql = "DELETE FROM users WHERE id = ?";
        return jdbcTemplate.update(sql, userId);
    }
}