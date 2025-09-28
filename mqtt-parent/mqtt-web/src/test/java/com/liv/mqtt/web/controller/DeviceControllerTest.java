package com.liv.mqtt.web.controller;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.util.Collections;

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

@WebMvcTest(DeviceController.class)
class DeviceControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private DeviceService deviceService;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void testGetDevicesByUserId() throws Exception {
        Device device = new Device();
        device.setId(1L);
        device.setDeviceName("Temp Sensor");

        Mockito.when(deviceService.findByUserId(1L))
                .thenReturn(Collections.singletonList(device));

        mockMvc.perform(get("/api/devices/user/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].deviceName").value("Temp Sensor"));
    }

    @Test
    void testAddDevice() throws Exception {
        Device device = new Device();
        device.setId(1L);
        device.setDeviceName("New Device");

        Mockito.when(deviceService.save(any(Device.class)))
                .thenReturn(device);

        mockMvc.perform(post("/api/devices")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(device)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.deviceName").value("New Device"));
    }

    @Test
    void testUpdateDevice() throws Exception {
        Device device = new Device();
        device.setId(1L);
        device.setDeviceName("Updated Device");

        Mockito.when(deviceService.save(any(Device.class)))
                .thenReturn(device);

        mockMvc.perform(put("/api/devices/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(device)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.deviceName").value("Updated Device"));
    }

    @Test
    void testDeleteDevice() throws Exception {
        Mockito.doNothing().when(deviceService).deleteById(eq(1L));

        mockMvc.perform(delete("/api/devices/1"))
                .andExpect(status().isNoContent());
    }
}
