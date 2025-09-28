package com.liv.mqtt.web.controller;

import java.util.List;

import org.json.JSONArray;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import com.liv.mqtt.domain.entity.Device;
import com.liv.mqtt.domain.entity.User;
import com.liv.mqtt.web.service.UserService;

@RestController
@RequestMapping("/user/login")
@CrossOrigin(origins = "http://localhost:4200")
public class LoginController {

    @Autowired
    private UserService userService;

    @PostMapping
    public String login(@RequestParam String username, @RequestParam String password) {
        User user = userService.findByUsername(username)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Invalid credentials"));

        if (!user.getPassword().equals(password)) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Invalid credentials");
        }

        // Fetch the devices for the user
        List<Device> devices = userService.getDevicesForUser(user.getId());

        // Construct the JSON response
        JSONObject returnObj = new JSONObject();
        returnObj.put("response", "Login successfully");

        JSONArray devicesArray = new JSONArray();
        for (Device device : devices) {
            JSONObject deviceObj = new JSONObject();
            deviceObj.put("id", device.getId());
            deviceObj.put("deviceName", device.getDeviceName());
            deviceObj.put("highTempThreshold", device.getHighTempThreshold());
            deviceObj.put("lowTempThreshold", device.getLowTempThreshold());
            deviceObj.put("createdAt", device.getCreatedAt().toString());
            deviceObj.put("updatedAt", device.getUpdatedAt().toString());
            devicesArray.put(deviceObj);
        }

        returnObj.put("devices", devicesArray);

        return returnObj.toString();
    }
}
