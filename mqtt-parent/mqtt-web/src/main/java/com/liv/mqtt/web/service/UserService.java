package com.liv.mqtt.web.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.liv.mqtt.domain.entity.Device;
import com.liv.mqtt.domain.entity.User;
import com.liv.mqtt.domain.repository.DeviceRepository;
import com.liv.mqtt.domain.repository.UserRepository;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;
    
    @Autowired
    private DeviceRepository deviceRepository;

    public Optional<User> findByUsername(String username) {
        return userRepository.findByUsername(username);
    }
    public List<Device> getDevicesForUser(Long userId) {
        return deviceRepository.findByUserId(userId);
    }

    public User save(User user) {
        return userRepository.save(user);
    }
}
