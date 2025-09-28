package com.liv.mqtt.admin.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.socket.config.annotation.EnableWebSocket;
import org.springframework.web.socket.config.annotation.WebSocketConfigurer;
import org.springframework.web.socket.config.annotation.WebSocketHandlerRegistry;

import com.liv.mqtt.admin.service.WebSocketService;

@Configuration
@EnableWebSocket
public class WebSocketConfig implements WebSocketConfigurer {
	
	 @Autowired
	 private final WebSocketService deviceWebSocketHandler;

	    public WebSocketConfig(WebSocketService deviceWebSocketHandler) {
	        this.deviceWebSocketHandler = deviceWebSocketHandler;
	    }
	    
	    
    @Override
    public void registerWebSocketHandlers(WebSocketHandlerRegistry registry) {
        registry.addHandler(deviceWebSocketHandler, "/socket")
                .setAllowedOrigins("*"); // Adjust according to your needs
    }
}
