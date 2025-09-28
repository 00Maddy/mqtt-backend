package com.liv.mqtt.web.service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.liv.mqtt.domain.entity.Atmevent;
import com.liv.mqtt.domain.entity.Device;
import com.liv.mqtt.domain.repository.AtmeventRepository;
import com.liv.mqtt.domain.repository.DeviceRepository;
import com.liv.mqtt.domain.repository.UserRepository;

@Service
public class DashboardServiceImpl implements DashboardService {

	@Autowired
    private AtmeventRepository atmeventRepository;

	@Autowired
    private DeviceRepository deviceRepository;
    
	@Autowired
    private UserRepository userRepository;

    @Override
    public List<Atmevent> getDailyDataForDevice(Long deviceId, LocalDate date) {
        LocalDateTime startDateTime = date.atStartOfDay();
        LocalDateTime endDateTime = date.plusDays(1).atStartOfDay();
        return atmeventRepository.findByIdDeviceIdAndIdRecordedAtBetweenOrderByIdRecordedAtAsc(deviceId, startDateTime, endDateTime);
    }

    @Override
    public List<Device> getDevicesForUser(Long userId) {
        return deviceRepository.findByUserId(userId);
    }
    
    public List<Device> getDevicesForUserByUsername(String username) {
        var user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));
        return deviceRepository.findByUserId(user.getId());
    }
}
