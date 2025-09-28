package com.liv.mqtt.admin.service;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import org.springframework.stereotype.Component;
import org.springframework.web.socket.CloseStatus;
import org.springframework.web.socket.TextMessage;
import org.springframework.web.socket.WebSocketSession;
import org.springframework.web.socket.handler.TextWebSocketHandler;

@Component(value = "WebSocketService")
public class WebSocketService extends TextWebSocketHandler {

    private final Map<String, WebSocketSession> sessions = new ConcurrentHashMap<>();
    Map<WebSocketSession, String> sessionDeviceMap = new ConcurrentHashMap<>();
    
    // Sends device data to the specific user
    public void sendDeviceDataToUser(String deviceName, String data) {
        sessionDeviceMap.forEach((session, device) -> {
            String cleanedDevice = device.replaceAll("^\"|\"$", "").trim();

//            System.out.println("Device in map: \"" + device + "\"");
//            System.out.println("Device name to compare: \"" + deviceName + "\"");
            if (deviceName.equals(cleanedDevice) && session.isOpen()) {
                try {
                    session.sendMessage(new TextMessage(data));
                } catch (Exception e) {
                    e.printStackTrace(); // Consider using a logging framework here
                }
            }
        });
    }

    @Override
    public void afterConnectionEstablished(WebSocketSession session) throws Exception {
        // Handle session establishment
        System.out.println("WebSocket connection established: " + session.getId());
        sessions.put(session.getId(), session);
    }

    @Override
    protected void handleTextMessage(WebSocketSession session, TextMessage message) throws Exception {
        String deviceName = message.getPayload();
        sessionDeviceMap.put(session, deviceName);
        System.out.println("Received device name: " + deviceName + " for session: " + session.getId());
    }

    @Override
    public void afterConnectionClosed(WebSocketSession session, CloseStatus status) throws Exception {
        // Clean up on connection close
        sessions.remove(session.getId());
        sessionDeviceMap.remove(session);
        System.out.println("WebSocket connection closed: " + session.getId());
    }
    
    // Broadcasts a message to all connected sessions
    public void broadcastMessage(String message) {
    	TextMessage textMessage = new TextMessage(message);
        for (WebSocketSession session : sessionDeviceMap.keySet()) {
            if (session.isOpen()) {
            	 try {
                     session.sendMessage(new TextMessage(message));
                 } catch (Exception e) {
                     e.printStackTrace(); // Consider using a logging framework here
                 }
            }
        }
    }
    
    public Map<WebSocketSession, String> getSession(){
    	return sessionDeviceMap;
    }
}
