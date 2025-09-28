package com.liv.mqtt.admin.config;

import java.time.LocalDateTime;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.liv.mqtt.admin.service.AtmeventService;
import com.liv.mqtt.domain.entity.Atmevent;
import com.liv.mqtt.domain.entity.AtmeventId;
import com.liv.mqtt.domain.entity.Device;
import com.liv.mqtt.domain.repository.DeviceRepository;

@Service
public class MqttConfigService {

	@Autowired
	DeviceRepository deviceRepository;
	
	private static final Logger LOGGER = LoggerFactory.getLogger(MqttConfigService.class.getSimpleName());
	
	@Autowired
	public AtmeventService atmeventService;
	
	private static Map<String, Date> lastDataProcess = new HashMap<>(0);
	
	public Device getVehicleByname(String devicename) {

		Device v = null;
		try {
			List<Device> ve = deviceRepository.findByDeviceName(devicename);
			v = ve.size() > 0 ? ve.get(0) : null;
		} catch (Exception e) {
			LOGGER.error("Exception occured in getVehicleByUUID :: ", e);
		}
		return v;
	}
	
	public void persistTemperatureData(String devicename, String message) {
	    // Fetch the Device object using the device name
	    Device device = getVehicleByname(devicename);
	    
	    if (device != null) {
	        Atmevent atmevent = new Atmevent();
	        
	        // Set the Device object
	        atmevent.setDevice(device);
	        
	        // Convert the temperature message to a Float and set it
	        try {
	            Float temperature = Float.parseFloat(message);
	            atmevent.setTemperature(temperature);
	        } catch (NumberFormatException e) {
	            System.err.println("Invalid temperature format: " + message);
	            return; // Exit the method if the temperature is invalid
	        }
	        
	        atmevent.setHumidity(null); // Assuming humidity is not applicable here
	        atmevent.setIoEvent(null); // Assuming IO event is not applicable here
	        AtmeventId atmId = new AtmeventId();
	        atmId.setDeviceId(device.getId());
	        atmId.setRecordedAt(LocalDateTime.now());
	        atmevent.setId(atmId);
	        
	        // Process and save the Atmevent object
	        atmeventService.processAndSaveAtmevent(atmevent, true);
	    } else {
	        System.err.println("Device not found for name: " + devicename);
	    }
	}

	public void persistHumidityData(String devicename, String message) {
		 // Fetch the Device object using the device name
	    Device device = getVehicleByname(devicename);
	    
	    if (device != null) {
	        Atmevent atmevent = new Atmevent();
	        
	        // Set the Device object
	        atmevent.setDevice(device);
	        
	        // Convert the temperature message to a Float and set it
	        try {
	            Float humidity = Float.parseFloat(message);
	            atmevent.setHumidity(humidity);
	        } catch (NumberFormatException e) {
	            System.err.println("Invalid humidity format: " + message);
	            return; // Exit the method if the temperature is invalid
	        }
	        
	        atmevent.setTemperature(null); // Assuming humidity is not applicable here
	        atmevent.setIoEvent(null); // Assuming IO event is not applicable here
	        AtmeventId atmId = new AtmeventId();
	        atmId.setDeviceId(device.getId());
	        atmId.setRecordedAt(LocalDateTime.now());
	        atmevent.setId(atmId);
	        
	        // Process and save the Atmevent object
	        atmeventService.processAndSaveAtmevent(atmevent, false);
	    } else {
	        System.err.println("Device not found for name: " + devicename);
	    }
	}
}
