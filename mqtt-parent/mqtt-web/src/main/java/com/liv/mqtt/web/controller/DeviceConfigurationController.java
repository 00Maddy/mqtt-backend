package com.liv.mqtt.web.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.liv.mqtt.domain.entity.Device;
import com.liv.mqtt.web.service.DeviceService;

@RestController
@RequestMapping("/devices")
public class DeviceConfigurationController {

    @Autowired
    private DeviceService deviceService;

    @PostMapping
    public Device createDevice(@RequestBody Device device) {
        return deviceService.save(device);
    }

    @PutMapping("/{id}")
    public Device updateDevice(@PathVariable Long id, @RequestBody Device device) {
        device.setId(id);
        return deviceService.save(device);
    }

//    @DeleteMapping("/{id}")
//    public void deleteDevice(@PathVariable Long id) {
//        deviceService.deleteById(id);
//    }
}
