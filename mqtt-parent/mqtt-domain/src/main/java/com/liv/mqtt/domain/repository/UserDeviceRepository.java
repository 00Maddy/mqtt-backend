package com.liv.mqtt.domain.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.liv.mqtt.domain.entity.UserDevice;
import com.liv.mqtt.domain.entity.UserDeviceKey;

@Repository
public interface UserDeviceRepository extends JpaRepository<UserDevice, UserDeviceKey> {
}

