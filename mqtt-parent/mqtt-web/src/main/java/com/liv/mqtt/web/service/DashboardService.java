package com.liv.mqtt.web.service;

import java.time.LocalDate;
import java.util.List;

import com.liv.mqtt.domain.entity.Atmevent;
import com.liv.mqtt.domain.entity.Device;

public interface DashboardService {
    List<Atmevent> getDailyDataForDevice(Long deviceId, LocalDate date);
    List<Device> getDevicesForUser(Long userId);
    List<Device> getDevicesForUserByUsername(String username);
}
