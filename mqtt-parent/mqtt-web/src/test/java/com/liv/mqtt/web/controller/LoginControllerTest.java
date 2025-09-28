package com.liv.mqtt.web.controller;

import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.ArgumentMatchers.eq;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import com.liv.mqtt.domain.entity.Device;
import com.liv.mqtt.domain.entity.User;
import com.liv.mqtt.web.service.UserService;

@WebMvcTest(LoginController.class)
class LoginControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private UserService userService;

    @Test
    void testLoginSuccess() throws Exception {
        // Arrange
        User mockUser = new User(1L, "testuser", "password123", null, null, null);
        Device mockDevice1 = new Device(1L, mockUser, "Device1", 30.0f, 15.0f,
                LocalDateTime.now(), LocalDateTime.now());
        Device mockDevice2 = new Device(2L, mockUser, "Device2", 35.0f, 20.0f,
                LocalDateTime.now(), LocalDateTime.now());

        Mockito.when(userService.findByUsername(eq("testuser"))).thenReturn(Optional.of(mockUser));
        Mockito.when(userService.getDevicesForUser(anyLong()))
                .thenReturn(Arrays.asList(mockDevice1, mockDevice2));

        // Act & Assert
        mockMvc.perform(post("/user/login")
                        .param("username", "testuser")
                        .param("password", "password123")
                        .contentType(MediaType.APPLICATION_FORM_URLENCODED))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.response").value("Login successfully"))
                .andExpect(jsonPath("$.devices[0].deviceName").value("Device1"))
                .andExpect(jsonPath("$.devices[1].deviceName").value("Device2"));
    }

    @Test
    void testLoginInvalidPassword() throws Exception {
        // Arrange
        User mockUser = new User(1L, "testuser", "correctPassword", null, null, null);

        Mockito.when(userService.findByUsername(eq("testuser"))).thenReturn(Optional.of(mockUser));

        // Act & Assert
        mockMvc.perform(post("/user/login")
                        .param("username", "testuser")
                        .param("password", "wrongPassword")
                        .contentType(MediaType.APPLICATION_FORM_URLENCODED))
                .andExpect(status().isUnauthorized());
    }

    @Test
    void testLoginUserNotFound() throws Exception {
        // Arrange
        Mockito.when(userService.findByUsername(eq("missinguser"))).thenReturn(Optional.empty());

        // Act & Assert
        mockMvc.perform(post("/user/login")
                        .param("username", "missinguser")
                        .param("password", "anyPassword")
                        .contentType(MediaType.APPLICATION_FORM_URLENCODED))
                .andExpect(status().isUnauthorized());
    }
}