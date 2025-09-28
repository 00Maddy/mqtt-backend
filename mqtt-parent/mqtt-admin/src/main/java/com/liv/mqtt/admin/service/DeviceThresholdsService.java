package com.liv.mqtt.admin.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.liv.mqtt.domain.entity.DeviceThresholds;
import com.liv.mqtt.domain.repository.DeviceThresholdsRepository;

@Service
public class DeviceThresholdsService {

    @Autowired
    private DeviceThresholdsRepository repository;

    public DeviceThresholds getThresholdsByDeviceId(Long deviceId) {
        return repository.findByDeviceId(deviceId);
    }
}