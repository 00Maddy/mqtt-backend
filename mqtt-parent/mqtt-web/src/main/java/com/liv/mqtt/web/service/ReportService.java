package com.liv.mqtt.web.service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.liv.mqtt.domain.entity.Atmevent;
import com.liv.mqtt.domain.repository.AtmeventRepository;

@Service
public class ReportService {

    @Autowired
    private AtmeventRepository atmeventRepository;

    public List<Atmevent> getDailyReport(Long deviceId, LocalDate date) {
        LocalDateTime startOfDay = date.atStartOfDay();
        LocalDateTime endOfDay = date.atTime(LocalTime.MAX);
        List<Atmevent> atm =  atmeventRepository.findByIdDeviceIdAndIdRecordedAtBetween(deviceId, startOfDay, endOfDay);
        System.out.println(atm);
        return atm;
    }

    public List<Atmevent> getWeeklyReport(Long deviceId, LocalDate startDate) {
        LocalDateTime startOfWeek = startDate.atStartOfDay();
        LocalDateTime endOfWeek = startDate.plusDays(6).atTime(LocalTime.MAX);
        return atmeventRepository.findByIdDeviceIdAndIdRecordedAtBetween(deviceId, startOfWeek, endOfWeek);
    }

    public List<Atmevent> getMonthlyReport(Long deviceId, LocalDate startDate) {
        LocalDateTime startOfMonth = startDate.withDayOfMonth(1).atStartOfDay();
        LocalDateTime endOfMonth = startDate.withDayOfMonth(startDate.lengthOfMonth()).atTime(LocalTime.MAX);
        return atmeventRepository.findByIdDeviceIdAndIdRecordedAtBetween(deviceId, startOfMonth, endOfMonth);
    }

    public List<Atmevent> getYearlyReport(Long deviceId, LocalDate startDate) {
        LocalDateTime startOfYear = startDate.withDayOfYear(1).atStartOfDay();
        LocalDateTime endOfYear = startDate.withDayOfYear(startDate.lengthOfYear()).atTime(LocalTime.MAX);
        return atmeventRepository.findByIdDeviceIdAndIdRecordedAtBetween(deviceId, startOfYear, endOfYear);
    }

    public List<Atmevent> getCustomDateReport(Long deviceId, LocalDateTime startDateTime, LocalDateTime endDateTime) {
        return atmeventRepository.findByIdDeviceIdAndIdRecordedAtBetween(deviceId, startDateTime, endDateTime);
    }
}
