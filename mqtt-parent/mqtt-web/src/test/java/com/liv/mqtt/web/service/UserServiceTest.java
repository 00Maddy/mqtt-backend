package com.liv.mqtt.web.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import com.liv.mqtt.domain.entity.Device;
import com.liv.mqtt.domain.entity.User;
import com.liv.mqtt.domain.repository.DeviceRepository;
import com.liv.mqtt.domain.repository.UserRepository;

class UserServiceTest {

    @Mock
    private UserRepository userRepository;

    @Mock
    private DeviceRepository deviceRepository;

    @InjectMocks
    private UserService userService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testFindByUsername_found() {
        User user = new User();
        user.setId(1L);
        user.setUsername("testUser");
        user.setPassword("pass123");

        when(userRepository.findByUsername("testUser")).thenReturn(Optional.of(user));

        Optional<User> result = userService.findByUsername("testUser");

        assertThat(result).isPresent();
        assertThat(result.get().getUsername()).isEqualTo("testUser");
        verify(userRepository, times(1)).findByUsername("testUser");
    }

    @Test
    void testFindByUsername_notFound() {
        when(userRepository.findByUsername("unknown")).thenReturn(Optional.empty());

        Optional<User> result = userService.findByUsername("unknown");

        assertThat(result).isNotPresent();
        verify(userRepository, times(1)).findByUsername("unknown");
    }

    @Test
    void testGetDevicesForUser() {
        Long userId = 1L;
        Device device1 = new Device();
        device1.setId(10L);
        device1.setDeviceName("Device1");

        Device device2 = new Device();
        device2.setId(20L);
        device2.setDeviceName("Device2");

        when(deviceRepository.findByUserId(userId)).thenReturn(Arrays.asList(device1, device2));

        List<Device> result = userService.getDevicesForUser(userId);

        assertThat(result).hasSize(2);
        assertThat(result).extracting(Device::getDeviceName).containsExactly("Device1", "Device2");
        verify(deviceRepository, times(1)).findByUserId(userId);
    }

    @Test
    void testSaveUser() {
        User user = new User();
        user.setId(1L);
        user.setUsername("saveUser");
        user.setPassword("secret");

        when(userRepository.save(user)).thenReturn(user);

        User result = userService.save(user);

        assertThat(result).isNotNull();
        assertThat(result.getUsername()).isEqualTo("saveUser");
        verify(userRepository, times(1)).save(user);
    }
}
