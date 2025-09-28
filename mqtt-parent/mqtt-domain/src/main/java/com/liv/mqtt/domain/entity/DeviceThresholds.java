package com.liv.mqtt.domain.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name = "device_thresholds")
@Data
public class DeviceThresholds {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "device_id", nullable = false)
    private Device device;

    @Column(name = "high_temp_threshold", nullable = false)
    private Float highTempThreshold;

    @Column(name = "low_temp_threshold", nullable = false)
    private Float lowTempThreshold;

    @Column(name = "high_humidity_threshold", nullable = false)
    private Float highHumidityThreshold;

    @Column(name = "low_humidity_threshold", nullable = false)
    private Float lowHumidityThreshold;
}


