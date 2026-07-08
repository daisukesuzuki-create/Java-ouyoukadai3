package com.example.dockerapi.repository;

import com.example.dto.UserDto;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.JdbcTest;
import org.springframework.context.annotation.Import;

import static org.junit.jupiter.api.Assertions.*;

@JdbcTest
@Import(UserRepository.class)
class UserRepositoryTest {

    @Autowired
    private UserRepository userRepository;

    // GETテスト
    @Test
    void findByIdTest() {
        int id = userRepository.insert("Taro", "taro@test.com");

        UserDto user = userRepository.findById(id);

        assertEquals("Taro", user.getName());
        assertEquals("taro@test.com", user.getEmail());
    }

    // POSTテスト
    @Test
    void insertTest() {
        int id = userRepository.insert("Taro", "taro@test.com");

        assertTrue(id > 0);

        UserDto user = userRepository.findById(id);
        assertEquals("Taro", user.getName());
    }

    // PUTテスト
    @Test
    void updateTest() {
        int id = userRepository.insert("Taro", "taro@test.com");

        int result = userRepository.update(id, "Jiro", "jiro@test.com");

        assertEquals(1, result);

        UserDto user = userRepository.findById(id);
        assertEquals("Jiro", user.getName());
        assertEquals("jiro@test.com", user.getEmail());
    }

    // DELETEテスト
    @Test
    void deleteTest() {
        int id = userRepository.insert("Taro", "taro@test.com");

        int result = userRepository.delete(id);

        assertEquals(1, result);

        assertThrows(Exception.class, () -> userRepository.findById(id));
    }

    // DB接続確認テスト
    @Test
    void checkConnectionTest() {
        assertDoesNotThrow(() -> userRepository.checkConnection());
    }
}