package com.liv.mqtt.domain.repository;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.liv.mqtt.domain.entity.Atmevent;
import com.liv.mqtt.domain.entity.AtmeventId;

@Repository
public interface AtmeventRepository extends JpaRepository<Atmevent, AtmeventId> {

    List<Atmevent> findByIdDeviceIdAndIdRecordedAtBetweenOrderByIdRecordedAtAsc(
        Long deviceId,
        LocalDateTime startDateTime,
        LocalDateTime endDateTime
    );

    List<Atmevent> findByIdDeviceIdAndIdRecordedAtBetween(
        Long deviceId,
        LocalDateTime startDateTime,
        LocalDateTime endDateTime
    );
}
