package com.liv.mqtt.web.controller;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;

import com.liv.mqtt.domain.entity.Atmevent;
import com.liv.mqtt.domain.entity.Device;
import com.liv.mqtt.web.service.DashboardService;

@WebMvcTest(DashboardController.class)
@ActiveProfiles("test")
@AutoConfigureMockMvc
class DashboardControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private DashboardService dashboardService;

    @Test
    void testGetDailyDataForDevice() throws Exception {
        // Arrange
        Long deviceId = 1L;
        String date = "2023-10-01";
        LocalDate localDate = LocalDate.parse(date);

        List<Atmevent> mockEvents = Arrays.asList(
        	    new Atmevent(1l, new Device(1L, null, "Device1", null, null, null, null), 
        	                 25.5f, 60.0f, "Event1", localDate.atStartOfDay()),
        	    new Atmevent(2l, new Device(2L, null, "Device2", null, null, null, null), 
        	                 26.0f, 65.0f, "Event2", localDate.atStartOfDay())
        	);


        when(dashboardService.getDailyDataForDevice(deviceId, localDate)).thenReturn(mockEvents);

        // Act & Assert
        mockMvc.perform(get("/dashboard/daily-data")
                .param("deviceId", deviceId.toString())
                .param("date", date))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.size()").value(2))
                .andExpect(jsonPath("$[0].id").value(1))
                .andExpect(jsonPath("$[0].ioEvent").value("Event1"))
                .andExpect(jsonPath("$[1].id").value(2))
                .andExpect(jsonPath("$[1].ioEvent").value("Event2"));
    }

    @Test
    void testGetDevicesForUser() throws Exception {
        // Arrange
        Long userId = 1L;

        List<Device> mockDevices = Arrays.asList(
        	    new Device(1L, null, "Device1", 30.0f, 15.0f, LocalDateTime.now(), LocalDateTime.now()),
        	    new Device(2L, null, "Device2", 35.0f, 20.0f, LocalDateTime.now(), LocalDateTime.now())
        	);

        when(dashboardService.getDevicesForUser(userId)).thenReturn(mockDevices);

        // Act & Assert
        mockMvc.perform(get("/dashboard/devices")
                .param("userId", userId.toString()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.size()").value(2))
                .andExpect(jsonPath("$[0].id").value(1))
                .andExpect(jsonPath("$[0].deviceName").value("Device1"))
                .andExpect(jsonPath("$[1].id").value(2))
                .andExpect(jsonPath("$[1].deviceName").value("Device2"));
    }
}

