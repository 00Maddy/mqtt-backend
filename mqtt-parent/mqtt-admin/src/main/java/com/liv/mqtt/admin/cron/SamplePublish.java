package com.liv.mqtt.admin.cron;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.liv.mqtt.admin.service.MqttService;

@Component
public class SamplePublish {

	@Autowired
    private MqttService mqttService;

    private static final String TOPIC = "myTopic";
    private static final String MESSAGE = "Hello, MQTT!----------Sample DAta";

//    @Scheduled(cron = "*/20 * * ? * *", zone = "Asia/Kolkata")
    public void publishMessage() {
        mqttService.publish(TOPIC, MESSAGE);
        System.out.println("Published message: " + MESSAGE + " to topic: " + TOPIC);
    }
}
