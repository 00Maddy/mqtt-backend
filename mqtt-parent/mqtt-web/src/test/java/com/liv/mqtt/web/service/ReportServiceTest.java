package com.liv.mqtt.web.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.Collections;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import com.liv.mqtt.domain.entity.Atmevent;
import com.liv.mqtt.domain.repository.AtmeventRepository;

class ReportServiceTest {

    @Mock
    private AtmeventRepository atmeventRepository;

    @InjectMocks
    private ReportService reportService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testGetDailyReport() {
        Long deviceId = 1L;
        LocalDate date = LocalDate.of(2023, 10, 1);
        LocalDateTime expectedStart = date.atStartOfDay();
        LocalDateTime expectedEnd = date.atTime(LocalTime.MAX);

        Atmevent event = new Atmevent();
        when(atmeventRepository.findByIdDeviceIdAndIdRecordedAtBetween(deviceId, expectedStart, expectedEnd))
                .thenReturn(Collections.singletonList(event));

        List<Atmevent> result = reportService.getDailyReport(deviceId, date);

        assertThat(result).hasSize(1);
        verify(atmeventRepository, times(1))
                .findByIdDeviceIdAndIdRecordedAtBetween(deviceId, expectedStart, expectedEnd);
    }

    @Test
    void testGetWeeklyReport() {
        Long deviceId = 1L;
        LocalDate startDate = LocalDate.of(2023, 10, 1);
        LocalDateTime expectedStart = startDate.atStartOfDay();
        LocalDateTime expectedEnd = startDate.plusDays(6).atTime(LocalTime.MAX);

        reportService.getWeeklyReport(deviceId, startDate);

        verify(atmeventRepository).findByIdDeviceIdAndIdRecordedAtBetween(deviceId, expectedStart, expectedEnd);
    }

    @Test
    void testGetMonthlyReport() {
        Long deviceId = 1L;
        LocalDate startDate = LocalDate.of(2023, 10, 15);
        LocalDateTime expectedStart = startDate.withDayOfMonth(1).atStartOfDay();
        LocalDateTime expectedEnd = startDate.withDayOfMonth(startDate.lengthOfMonth()).atTime(LocalTime.MAX);

        reportService.getMonthlyReport(deviceId, startDate);

        verify(atmeventRepository).findByIdDeviceIdAndIdRecordedAtBetween(deviceId, expectedStart, expectedEnd);
    }

    @Test
    void testGetYearlyReport() {
        Long deviceId = 1L;
        LocalDate startDate = LocalDate.of(2023, 5, 20);
        LocalDateTime expectedStart = startDate.withDayOfYear(1).atStartOfDay();
        LocalDateTime expectedEnd = startDate.withDayOfYear(startDate.lengthOfYear()).atTime(LocalTime.MAX);

        reportService.getYearlyReport(deviceId, startDate);

        verify(atmeventRepository).findByIdDeviceIdAndIdRecordedAtBetween(deviceId, expectedStart, expectedEnd);
    }

    @Test
    void testGetCustomDateReport() {
        Long deviceId = 1L;
        LocalDateTime start = LocalDateTime.of(2023, 10, 1, 10, 0);
        LocalDateTime end = LocalDateTime.of(2023, 10, 2, 18, 0);

        reportService.getCustomDateReport(deviceId, start, end);

        verify(atmeventRepository).findByIdDeviceIdAndIdRecordedAtBetween(deviceId, start, end);
    }
}
