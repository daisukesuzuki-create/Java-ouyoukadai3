package com.example.dockerapi.service;

import com.example.dto.CreateUserRequest;
import com.example.dto.UpdateUserRequest;
import com.example.dto.UserDto;
import com.example.dockerapi.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.springframework.web.server.ResponseStatusException;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class UserServiceTest {

    private final UserRepository userRepository = mock(UserRepository.class);
    private final UserService userService = new UserService(userRepository);

    // DB接続テスト
    @Test
    void checkDbSuccessTest() {
        doNothing().when(userRepository).checkConnection();

        String result = userService.checkDb();

        assertEquals("Database connection is successful!", result);
        verify(userRepository, times(1)).checkConnection();
    }

    // DB接続失敗テスト
    @Test
    void checkDbFailedTest() {
        doThrow(new RuntimeException()).when(userRepository).checkConnection();

        String result = userService.checkDb();

        assertEquals("Database connection failed!", result);
        verify(userRepository, times(1)).checkConnection();
    }

    // GET
    @Test
    void getUserTestSuccess() {
        when(userRepository.findById(1))
                .thenReturn(new UserDto(1, "Taro", "taro@test.com"));

        UserDto result = userService.getUser(1);

        assertEquals("Taro", result.getName());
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

        CreateUserRequest request = new CreateUserRequest();
        request.setName("Taro");
        request.setEmail("taro@test.com");

        UserDto result = userService.createUser(request);

        assertEquals("Taro", result.getName());
    }

    // PUT
    @Test
    void updateUserTestSuccess() {
        when(userRepository.update(1, "Jiro", "jiro@test.com"))
                .thenReturn(1);

        UpdateUserRequest request = new UpdateUserRequest();
        request.setName("Jiro");
        request.setEmail("jiro@test.com");

        UserDto result = userService.updateUser(1, request);

        assertEquals("Jiro", result.getName());
    }

    @Test
    void updateUserTestFail() {
        when(userRepository.update(1, "Jiro", "jiro@test.com"))
                .thenReturn(0);

        UpdateUserRequest request = new UpdateUserRequest();
        request.setName("Jiro");
        request.setEmail("jiro@test.com");

        assertThrows(ResponseStatusException.class,
                () -> userService.updateUser(1, request));
    }

    // DELETE
    @Test
    void deleteUserTestSuccess() {
        when(userRepository.delete(1))
                .thenReturn(1);

        String result = userService.deleteUser(1);

        assertEquals("User deleted successfully", result);
    }

    @Test
    void deleteUserTestFail() {
        when(userRepository.delete(1))
                .thenReturn(0);

        assertThrows(ResponseStatusException.class,
                () -> userService.deleteUser(1));
    }
}