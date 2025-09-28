package com.liv.mqtt.web.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import com.liv.mqtt.domain.entity.Atmevent;
import com.liv.mqtt.domain.entity.AtmeventId;
import com.liv.mqtt.domain.entity.Device;
import com.liv.mqtt.domain.repository.AtmeventRepository;
import com.liv.mqtt.domain.repository.DeviceRepository;

class DashboardServiceImplTest {

    @Mock
    private AtmeventRepository atmeventRepository;

    @Mock
    private DeviceRepository deviceRepository;

    @InjectMocks
    private DashboardServiceImpl dashboardService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testGetDailyDataForDevice_returnsEvents() {
        Long deviceId = 1L;
        LocalDate date = LocalDate.of(2023, 10, 1);
        LocalDateTime startDateTime = date.atStartOfDay();
        LocalDateTime endDateTime = date.plusDays(1).atStartOfDay();

        LocalDateTime now = LocalDateTime.now();

        Atmevent event1 = new Atmevent();
        event1.setId(new AtmeventId(deviceId, now));

        Atmevent event2 = new Atmevent();
        event2.setId(new AtmeventId(deviceId, now.plusHours(1)));


        when(atmeventRepository.findByIdDeviceIdAndIdRecordedAtBetweenOrderByIdRecordedAtAsc(
                deviceId, startDateTime, endDateTime
        )).thenReturn(Arrays.asList(event1, event2));

        List<Atmevent> result = dashboardService.getDailyDataForDevice(deviceId, date);

        assertThat(result).hasSize(2);
        verify(atmeventRepository, times(1))
                .findByIdDeviceIdAndIdRecordedAtBetweenOrderByIdRecordedAtAsc(deviceId, startDateTime, endDateTime);
    }

    @Test
    void testGetDailyDataForDevice_returnsEmptyList() {
        Long deviceId = 1L;
        LocalDate date = LocalDate.of(2023, 10, 1);
        LocalDateTime startDateTime = date.atStartOfDay();
        LocalDateTime endDateTime = date.plusDays(1).atStartOfDay();

        when(atmeventRepository.findByIdDeviceIdAndIdRecordedAtBetweenOrderByIdRecordedAtAsc(
                deviceId, startDateTime, endDateTime
        )).thenReturn(Collections.emptyList());

        List<Atmevent> result = dashboardService.getDailyDataForDevice(deviceId, date);

        assertThat(result).isEmpty();
    }

    @Test
    void testGetDevicesForUser_returnsDevices() {
        Long userId = 1L;
        Device device1 = new Device();
        device1.setId(1L);
        Device device2 = new Device();
        device2.setId(2L);

        when(deviceRepository.findByUserId(userId)).thenReturn(Arrays.asList(device1, device2));

        List<Device> result = dashboardService.getDevicesForUser(userId);

        assertThat(result).hasSize(2);
        verify(deviceRepository, times(1)).findByUserId(userId);
    }

    @Test
    void testGetDevicesForUser_returnsEmptyList() {
        Long userId = 1L;
        when(deviceRepository.findByUserId(userId)).thenReturn(Collections.emptyList());

        List<Device> result = dashboardService.getDevicesForUser(userId);

        assertThat(result).isEmpty();
    }
}
