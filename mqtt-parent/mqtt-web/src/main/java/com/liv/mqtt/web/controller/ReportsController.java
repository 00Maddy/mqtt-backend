package com.liv.mqtt.web.controller;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.liv.mqtt.domain.entity.Atmevent;
import com.liv.mqtt.web.service.ReportService;

@RestController
@RequestMapping("/reports")
@CrossOrigin(origins = "http://localhost:4200")
public class ReportsController {

    @Autowired
    private ReportService reportService;

    @GetMapping("/daily/{deviceId}")
    public List<Atmevent> getDailyReport(@PathVariable Long deviceId, @RequestParam String date) {
        LocalDate localDate = LocalDate.parse(date);
        return reportService.getDailyReport(deviceId, localDate);
    }

    @GetMapping("/weekly/{deviceId}")
    public List<Atmevent> getWeeklyReport(@PathVariable Long deviceId, @RequestParam String startDate) {
        LocalDate localDate = LocalDate.parse(startDate);
        return reportService.getWeeklyReport(deviceId, localDate);
    }

    @GetMapping("/monthly/{deviceId}")
    public List<Atmevent> getMonthlyReport(@PathVariable Long deviceId, @RequestParam String startDate) {
        LocalDate localDate = LocalDate.parse(startDate);
        return reportService.getMonthlyReport(deviceId, localDate);
    }

    @GetMapping("/yearly/{deviceId}")
    public List<Atmevent> getYearlyReport(@PathVariable Long deviceId, @RequestParam String startDate) {
        LocalDate localDate = LocalDate.parse(startDate);
        return reportService.getYearlyReport(deviceId, localDate);
    }

    @GetMapping("/custom/{deviceId}")
    public List<Atmevent> getCustomDateReport(@PathVariable Long deviceId,
                                              @RequestParam String startDateTime,
                                              @RequestParam String endDateTime) {
        LocalDateTime start = LocalDateTime.parse(startDateTime);
        LocalDateTime end = LocalDateTime.parse(endDateTime);
        return reportService.getCustomDateReport(deviceId, start, end);
    }
}
