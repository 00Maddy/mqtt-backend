package com.liv.mqtt.domain.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.MapsId;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "atmevent")
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Atmevent {

    @EmbeddedId
    private AtmeventId id;

    @MapsId("deviceId")
    @ManyToOne
    @JoinColumn(name = "device_id", nullable = false)
    private Device device;

    @Column(nullable = false)
    private Float temperature;

    @Column(nullable = false)
    private Float humidity;

    @Column(name = "io_event")
    private String ioEvent;
    
    public Atmevent(Long deviceId, Device device, Float temperature, Float humidity, String ioEvent, LocalDateTime recordedAt) {
        this.id = new AtmeventId(deviceId, recordedAt);
        this.device = device;
        this.temperature = temperature;
        this.humidity = humidity;
        this.ioEvent = ioEvent;
    }
}

