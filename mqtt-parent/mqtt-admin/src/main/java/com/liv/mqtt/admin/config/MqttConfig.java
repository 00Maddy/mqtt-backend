package com.liv.mqtt.admin.config;

import org.eclipse.paho.client.mqttv3.MqttConnectOptions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.integration.annotation.ServiceActivator;
import org.springframework.integration.channel.DirectChannel;
import org.springframework.integration.core.MessageProducer;
import org.springframework.integration.mqtt.core.DefaultMqttPahoClientFactory;
import org.springframework.integration.mqtt.core.MqttPahoClientFactory;
import org.springframework.integration.mqtt.inbound.MqttPahoMessageDrivenChannelAdapter;
import org.springframework.integration.mqtt.outbound.MqttPahoMessageHandler;
import org.springframework.integration.mqtt.support.DefaultPahoMessageConverter;
import org.springframework.messaging.MessageChannel;
import org.springframework.messaging.MessageHandler;

@Configuration
public class MqttConfig {

	@Value("${mqtt.broker-url}")
	public String brokerUrl;

	@Value("${mqtt.client-id}")
	public String clientId;

	@Value("${mqtt.topic:myTopic}")
	public String defaultTopic;

	@Autowired
	private MqttConfigService mqttconfigService;

	@Bean
	public MqttPahoClientFactory mqttClientFactory() {
		DefaultMqttPahoClientFactory factory = new DefaultMqttPahoClientFactory();
		MqttConnectOptions options = new MqttConnectOptions();
		options.setServerURIs(new String[] { brokerUrl });
		options.setAutomaticReconnect(true); // <--- Enable auto reconnect
		options.setCleanSession(true); // Optional: keep session clean
		options.setConnectionTimeout(10); // Timeout in seconds
		options.setKeepAliveInterval(30); // Ping interval
		factory.setConnectionOptions(options);
		return factory;
	}

	@Bean
	public MessageChannel mqttInputChannel() {
		return new DirectChannel();
	}

	@Bean
	public MessageProducer inbound() {
		String[] topics = defaultTopic.split(",");
		MqttPahoMessageDrivenChannelAdapter adapter = new MqttPahoMessageDrivenChannelAdapter(clientId + "_inbound",
				mqttClientFactory(), topics);
		adapter.setCompletionTimeout(5000);
		adapter.setConverter(new DefaultPahoMessageConverter());
		adapter.setQos(1);
		adapter.setOutputChannel(mqttInputChannel());
		return adapter;
	}

	@Bean
	@ServiceActivator(inputChannel = "mqttInputChannel")
	public MessageHandler handler() {
		return message -> {
			try {
				// Extract payload and topic
				String payload = (String) message.getPayload();
				String topic = (String) message.getHeaders().get("mqtt_receivedTopic");

				// Process the message based on the topic
				String[] topicNames = topic.split("/");
				String params = topicNames[topicNames.length - 1];
				String devicename = topicNames[2];

				switch (params) {
				case "temperature":
					// Process temperature data
					mqttconfigService.persistTemperatureData(devicename, payload);
//                    webSocketController.sendTemperatureUpdate(devicename, payload);
					break;
				case "humidity":
					// Process humidity data
					mqttconfigService.persistHumidityData(devicename, payload);
//                    webSocketController.sendHumidityUpdate(devicename, payload);
					break;
				default:
					// Handle unexpected topic
					System.out.println("Unknown parameter: " + params);
				}

			} catch (Exception e) {
				// Log the exception to avoid closing the MQTT connection
				System.err.println("Error processing MQTT message: " + e.getMessage());
				e.printStackTrace();
			}
		};
	}

	@Bean
	public MessageChannel mqttOutboundChannel() {
		return new DirectChannel();
	}

	@Bean
	@ServiceActivator(inputChannel = "mqttOutboundChannel")
	public MessageHandler mqttOutbound() {
		MqttPahoMessageHandler messageHandler = new MqttPahoMessageHandler(clientId + "_outbound", mqttClientFactory());
		messageHandler.setAsync(true);
		messageHandler.setDefaultTopic(defaultTopic);
		return messageHandler;
	}
}
