package com.liv.mqtt.admin.service;
import java.time.LocalDateTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import com.liv.mqtt.domain.entity.Alert;
import com.liv.mqtt.domain.entity.Atmevent;
import com.liv.mqtt.domain.entity.Device;
import com.liv.mqtt.domain.entity.DeviceThresholds;
import com.liv.mqtt.domain.repository.AlertRepository;
import com.liv.mqtt.domain.repository.AtmeventRepository;
import com.liv.mqtt.domain.repository.DeviceRepository;

@Service
public class AtmeventService {

    @Autowired
    private DeviceThresholdsService thresholdsService;

    @Autowired
    private AtmeventRepository atmeventRepository;

    @Autowired
    private AlertRepository alertRepository;

    @Autowired
    private DeviceRepository deviceRepository;
    
    @Autowired
    private WebSocketService websocketService;

    public void processAndSaveAtmevent(Atmevent atmevent, boolean isTemp) {
        DeviceThresholds thresholds = thresholdsService.getThresholdsByDeviceId(atmevent.getDevice().getId());
        Device device = atmevent.getDevice(); // The device associated with this event

        if (thresholds != null) {
            if (isTemp) {
                // Check temperature thresholds
                if (atmevent.getTemperature() != null && 
                   (atmevent.getTemperature() > thresholds.getHighTempThreshold() || 
                    atmevent.getTemperature() < thresholds.getLowTempThreshold())) {
                    // Create and save a temperature alert
                    Alert tempAlert = new Alert();
                    tempAlert.setDevice(device); // Set the Device object
                    tempAlert.setAlertType("TEMPERATURE");
                    tempAlert.setMessage("Temperature out of range: " + atmevent.getTemperature());
                    tempAlert.setCreatedAt(LocalDateTime.now());
                    alertRepository.save(tempAlert);
                }
            } else {
                // Check humidity thresholds
                if (atmevent.getHumidity() != null && 
                   (atmevent.getHumidity() > thresholds.getHighHumidityThreshold() || 
                    atmevent.getHumidity() < thresholds.getLowHumidityThreshold())) {
                    // Create and save a humidity alert
                    Alert humidityAlert = new Alert();
                    humidityAlert.setDevice(device); // Set the Device object
                    humidityAlert.setAlertType("HUMIDITY");
                    humidityAlert.setMessage("Humidity out of range: " + atmevent.getHumidity());
                    humidityAlert.setCreatedAt(LocalDateTime.now());
                    alertRepository.save(humidityAlert);
                }
            }
        }
        // Save the atmevent data
        atmeventRepository.save(atmevent);
        String deviceName = atmevent.getDevice().getDeviceName();
        String jsonData = convertAtmeventToJson(atmevent); // Convert Atmevent to JSON string
        websocketService.sendDeviceDataToUser(deviceName,jsonData);
    }

    private String convertAtmeventToJson(Atmevent atmevent) {
    	ObjectMapper mapper = new ObjectMapper();
        mapper.registerModule(new JavaTimeModule()); // Register module for Java 8 date/time types
        mapper.disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS); 
        try {
            return mapper.writeValueAsString(atmevent);
        } catch (JsonProcessingException e) {
            e.printStackTrace();
            return "{}";
        }
    }

}
