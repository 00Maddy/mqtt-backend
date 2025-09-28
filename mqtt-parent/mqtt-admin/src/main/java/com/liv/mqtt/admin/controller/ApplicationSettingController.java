package com.liv.mqtt.admin.controller;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.socket.WebSocketSession;

import com.liv.mqtt.admin.service.ApplicationSettingService;
import com.liv.mqtt.admin.service.WebSocketService;

@RestController
@RequestMapping("/api/settings")
public class ApplicationSettingController {

    @Autowired
    private ApplicationSettingService settingService;
    
    @Autowired
    private WebSocketService webSocket;

    @GetMapping("/{key}")
    public String getSetting(@PathVariable String key) {
        return settingService.getSetting(key);
    }

    @PutMapping("/{key}")
    public void updateSetting(@PathVariable String key, @RequestParam String value) {
        settingService.updateSetting(key, value);
    }
    
    @GetMapping("/session")
    public Map<WebSocketSession, String> getSession(){
    	return webSocket.getSession();
    }
}
