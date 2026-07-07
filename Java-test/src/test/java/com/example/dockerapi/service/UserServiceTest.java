package com.example.dockerapi.service;

import com.example.dockerapi.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.springframework.web.server.ResponseStatusException;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class UserServiceTest {

    private final UserRepository userRepository = mock(UserRepository.class);
    private final UserService userService = new UserService(userRepository);

    //DB接続テスト
    @Test
    void checkDbSuccessTest() {
        // 例外を発生させない = 接続成功
        doNothing().when(userRepository)
        .checkConnection();
        String result =userService.checkDb();
        assertEquals(
                "Database connection is successful!",
                result
        );
        verify(
                userRepository,
                times(1)
        ).checkConnection();
}

    // DB接続失敗テスト
    @Test
    void checkDbFailedTest() {
        doThrow(new RuntimeException())
        .when(userRepository)
        .checkConnection();
        String result =userService.checkDb();
        assertEquals(
                "Database connection failed!",
                result
        );
        verify(
                userRepository,
                times(1)
        ).checkConnection();
    }

    // GET
    @Test
    void getUserTestSuccess() {
        when(userRepository.findById(1)).thenReturn(Map.of("id", 1, "name", "Taro"));
        Map<String, Object> result = userService.getUser(1);
        assertEquals("Taro", result.get("name"));
    }

    @Test
    void getUserTestFail() {
        when(userRepository.findById(1))
                .thenThrow(new RuntimeException());

        assertThrows(ResponseStatusException.class,
                () -> userService.getUser(1));
    }

    // POST
    @Test
    void createUserTest() {
        when(userRepository.insert("Taro", "taro@test.com"))
                .thenReturn(1);

        Map<String, Object> result =
                userService.createUser(Map.of(
                        "name", "Taro",
                        "email", "taro@test.com"
                ));

        assertEquals("Taro", result.get("name"));
    }

    // PUT
    @Test
    void updateUserTestSuccess() {
        when(userRepository.update(1, "Jiro", "jiro@test.com"))
                .thenReturn(1);

        Map<String, Object> result =
                userService.updateUser(1, Map.of(
                        "name", "Jiro",
                        "email", "jiro@test.com"
                ));

        assertEquals("Jiro", result.get("name"));
    }

    @Test
    void updateUserTestFail() {
        when(userRepository.update(1, "Jiro", "jiro@test.com"))
                .thenReturn(0);

        assertThrows(ResponseStatusException.class,
                () -> userService.updateUser(1, Map.of(
                        "name", "Jiro",
                        "email", "jiro@test.com"
                )));
    }

    // DELETE
    @Test
    void deleteUserTestSuccess() {
        when(userRepository.delete(1))
                .thenReturn(1);

        Map<String, String> result = userService.deleteUser(1);

        assertEquals("User deleted successfully", result.get("message"));
    }

    @Test
    void deleteUserTestFail() {
        when(userRepository.delete(1))
                .thenReturn(0);

        assertThrows(ResponseStatusException.class,
                () -> userService.deleteUser(1));
    }
}