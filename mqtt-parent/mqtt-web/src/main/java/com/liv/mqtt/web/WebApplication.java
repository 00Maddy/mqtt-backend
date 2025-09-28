package com.liv.mqtt.web;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication(scanBasePackages = {"com.liv.mqtt"})
@EnableJpaRepositories(basePackages = "com.liv.mqtt.domain.repository")
@EntityScan(basePackages = "com.liv.mqtt.domain.entity")
public class WebApplication {
    public static void main(String[] args) {
        SpringApplication.run(WebApplication.class, args);
    }
}
