package com.liv.mqtt.domain.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.liv.mqtt.domain.entity.DeviceThresholds;

@Repository
public interface DeviceThresholdsRepository extends JpaRepository<DeviceThresholds, Long> {
    DeviceThresholds findByDeviceId(Long deviceId);
}
