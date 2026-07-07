package com.example.dockerapi.controller;

import com.example.dockerapi.service.UserService;
import com.fasterxml.jackson.databind.ObjectMapper;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Map;

import static org.mockito.Mockito.when;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(HelloController.class)
class HelloControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private UserService userService;

    @Autowired
    private ObjectMapper objectMapper;

    

    // GET
    @Test
    void getUserTest() throws Exception {
        when(userService.getUser(1))
                .thenReturn(Map.of("id", 1, "name", "Taro"));

        mockMvc.perform(get("/users/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Taro"));
    }

    // POST
    @Test
    void createUserTest() throws Exception {

        Map<String, String> request =
                Map.of("name", "Taro", "email", "taro@test.com");

        when(userService.createUser(any()))
                .thenReturn(Map.of(
                        "id", 1,
                        "name", "Taro",
                        "email", "taro@test.com"
                ));

        mockMvc.perform(post("/users")
                .contentType("application/json")
                .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Taro"));
    }

    // PUT
    @Test
    void updateUserTest() throws Exception {

        Map<String, String> request =
                Map.of("name", "Jiro", "email", "jiro@test.com");

        when(userService.updateUser(eq(1), any()))
                .thenReturn(Map.of(
                        "id", 1,
                        "name", "Jiro",
                        "email", "jiro@test.com"
                ));

        mockMvc.perform(put("/users/1")
                .contentType("application/json")
                .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Jiro"));
    }

    // DELETE
    @Test
    void deleteUserTest() throws Exception {

        when(userService.deleteUser(1))
                .thenReturn(Map.of("message", "User deleted successfully"));

        mockMvc.perform(delete("/users/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.message")
                        .value("User deleted successfully"));
    }
}