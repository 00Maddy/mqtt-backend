package com.liv.mqtt.web.controller;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.liv.mqtt.domain.entity.Atmevent;
import com.liv.mqtt.domain.entity.Device;
import com.liv.mqtt.web.service.DashboardService;

@RestController
@RequestMapping("/dashboard")
@CrossOrigin(origins = "http://localhost:4200")
public class DashboardController {

//    @Autowired
//    private DashboardService dashboardService;

	private final DashboardService dashboardService;

	@Autowired
	public DashboardController(DashboardService dashboardService) {
		this.dashboardService = dashboardService;
	}

	@GetMapping("/daily-data")
	public List<Atmevent> getDailyDataForDevice(@RequestParam Long deviceId, @RequestParam String date) {
		LocalDate localDate = LocalDate.parse(date);
		return dashboardService.getDailyDataForDevice(deviceId, localDate);
	}

	@GetMapping("/devices")
	public List<Device> getDevicesForUser(@RequestParam Long userId) {
		return dashboardService.getDevicesForUser(userId);
	}
}
