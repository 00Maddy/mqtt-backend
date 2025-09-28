package com.liv.mqtt.web.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import com.liv.mqtt.domain.entity.Device;
import com.liv.mqtt.domain.repository.DeviceRepository;

class DeviceServiceTest {

    @Mock
    private DeviceRepository deviceRepository;

    @InjectMocks
    private DeviceService deviceService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testFindByUserId_returnsDevices() {
        Long userId = 1L;
        Device device1 = new Device();
        device1.setId(1L);
        device1.setDeviceName("Device1");

        Device device2 = new Device();
        device2.setId(2L);
        device2.setDeviceName("Device2");

        when(deviceRepository.findByUserId(userId)).thenReturn(Arrays.asList(device1, device2));

        List<Device> result = deviceService.findByUserId(userId);

        assertThat(result).hasSize(2);
        assertThat(result).extracting(Device::getDeviceName).containsExactly("Device1", "Device2");
        verify(deviceRepository, times(1)).findByUserId(userId);
    }

    @Test
    void testFindByUserId_returnsEmptyList() {
        Long userId = 99L;
        when(deviceRepository.findByUserId(userId)).thenReturn(Collections.emptyList());

        List<Device> result = deviceService.findByUserId(userId);

        assertThat(result).isEmpty();
        verify(deviceRepository, times(1)).findByUserId(userId);
    }

    @Test
    void testSaveDevice() {
        Device device = new Device();
        device.setId(1L);
        device.setDeviceName("TestDevice");

        when(deviceRepository.save(device)).thenReturn(device);

        Device result = deviceService.save(device);

        assertThat(result).isNotNull();
        assertThat(result.getDeviceName()).isEqualTo("TestDevice");
        verify(deviceRepository, times(1)).save(device);
    }
}
