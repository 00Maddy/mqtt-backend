package com.liv.mqtt.admin.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.integration.support.MessageBuilder;
import org.springframework.messaging.MessageChannel;
import org.springframework.stereotype.Service;

import com.liv.mqtt.admin.controller.WebSocketController;

@Service
public class MqttService {

    @Autowired
    private MessageChannel mqttOutboundChannel;
    
    @Autowired
    private WebSocketController webSocketController;

    public void publish(String topic, String payload) {
        mqttOutboundChannel.send(MessageBuilder.withPayload(payload)
                                               .setHeader("mqtt_topic", topic)
                                               .build());
    }
}
