package com.liv.mqtt.web.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.liv.mqtt.domain.entity.Device;
import com.liv.mqtt.domain.repository.DeviceRepository;

@Service
public class DeviceService {

    @Autowired
    private DeviceRepository deviceRepository;

    public List<Device> findByUserId(Long userId) {
        return deviceRepository.findByUserId(userId);
    }

    public Device save(Device device) {
        return deviceRepository.save(device);
    }
    
	public void deleteById(Long deviceId) {
		deviceRepository.deleteById(deviceId);
	}
}
