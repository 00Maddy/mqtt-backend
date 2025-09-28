package com.liv.mqtt.web.controller;

import static org.mockito.ArgumentMatchers.any;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.time.LocalDateTime;

import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.liv.mqtt.domain.entity.Device;
import com.liv.mqtt.web.service.DeviceService;

@WebMvcTest(DeviceConfigurationController.class)
class DeviceConfigurationControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private DeviceService deviceService;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void testCreateDevice() throws Exception {
        // Arrange
        Device deviceRequest = new Device(null, null, "Device1", 30.0f, 15.0f,
                LocalDateTime.now(), LocalDateTime.now());

        Device savedDevice = new Device(1L, null, "Device1", 30.0f, 15.0f,
                LocalDateTime.now(), LocalDateTime.now());

        Mockito.when(deviceService.save(any(Device.class))).thenReturn(savedDevice);

        // Act & Assert
        mockMvc.perform(post("/devices")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(deviceRequest)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.deviceName").value("Device1"))
                .andExpect(jsonPath("$.highTempThreshold").value(30.0))
                .andExpect(jsonPath("$.lowTempThreshold").value(15.0));
    }

    @Test
    void testUpdateDevice() throws Exception {
        // Arrange
        Long deviceId = 1L;
        Device deviceRequest = new Device(null, null, "UpdatedDevice", 40.0f, 20.0f,
                LocalDateTime.now(), LocalDateTime.now());

        Device updatedDevice = new Device(1L, null, "UpdatedDevice", 40.0f, 20.0f,
                LocalDateTime.now(), LocalDateTime.now());

        Mockito.when(deviceService.save(any(Device.class))).thenReturn(updatedDevice);

        // Act & Assert
        mockMvc.perform(put("/devices/{id}", deviceId)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(deviceRequest)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.deviceName").value("UpdatedDevice"))
                .andExpect(jsonPath("$.highTempThreshold").value(40.0))
                .andExpect(jsonPath("$.lowTempThreshold").value(20.0));
    }
}
