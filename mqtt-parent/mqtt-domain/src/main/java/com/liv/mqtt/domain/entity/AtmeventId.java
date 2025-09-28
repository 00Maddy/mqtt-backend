package com.liv.mqtt.domain.entity;

import java.io.Serializable;
import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Embeddable
@Data
@AllArgsConstructor
@NoArgsConstructor
public class AtmeventId implements Serializable {
	@Column(name = "device_id", nullable = false)
    private Long deviceId;

    @Column(name = "recorded_at", nullable = false)
    private LocalDateTime recordedAt;	
    
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof AtmeventId)) return false;
        AtmeventId that = (AtmeventId) o;
        return deviceId.equals(that.deviceId) &&
               recordedAt.equals(that.recordedAt);
    }
    
    @Override
    public int hashCode() {
        int result = deviceId != null ? deviceId.hashCode() : 0;
        result = 31 * result + (recordedAt != null ? recordedAt.hashCode() : 0);
        return result;
    }

}
