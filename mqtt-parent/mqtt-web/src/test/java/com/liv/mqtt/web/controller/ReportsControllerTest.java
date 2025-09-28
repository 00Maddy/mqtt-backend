package com.liv.mqtt.web.controller;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;

import com.liv.mqtt.domain.entity.Atmevent;
import com.liv.mqtt.domain.entity.AtmeventId;
import com.liv.mqtt.web.service.ReportService;

@WebMvcTest(ReportsController.class)
class ReportsControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private ReportService reportService;

    private Atmevent event1;
    private Atmevent event2;

    @BeforeEach
    void setup() {
        AtmeventId id1 = new AtmeventId(1l, LocalDateTime.now());
        AtmeventId id2 = new AtmeventId(2l, LocalDateTime.now().plusMinutes(5));

        event1 = new Atmevent();
        event1.setId(id1);
        event1.setTemperature(25.5f);
        event1.setHumidity(60.0f);

        event2 = new Atmevent();
        event2.setId(id2);
        event2.setTemperature(28.0f);
        event2.setHumidity(55.0f);
    }

    @Test
    void testGetDailyReport() throws Exception {
        List<Atmevent> events = Arrays.asList(event1, event2);
        when(reportService.getDailyReport(1L, LocalDate.parse("2025-09-11"))).thenReturn(events);

        mockMvc.perform(get("/reports/daily/1")
                        .param("date", "2025-09-11"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].temperature").value(25.5))
                .andExpect(jsonPath("$[1].humidity").value(55.0));
    }

    @Test
    void testGetWeeklyReport() throws Exception {
        List<Atmevent> events = Arrays.asList(event1);
        when(reportService.getWeeklyReport(1L, LocalDate.parse("2025-09-01"))).thenReturn(events);

        mockMvc.perform(get("/reports/weekly/1")
                        .param("startDate", "2025-09-01"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].id").value(1));
    }

    @Test
    void testGetMonthlyReport() throws Exception {
        when(reportService.getMonthlyReport(2L, LocalDate.parse("2025-09-01")))
                .thenReturn(Arrays.asList(event2));

        mockMvc.perform(get("/reports/monthly/2")
                        .param("startDate", "2025-09-01"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].temperature").value(28.0));
    }

    @Test
    void testGetYearlyReport() throws Exception {
        when(reportService.getYearlyReport(1L, LocalDate.parse("2025-01-01")))
                .thenReturn(Arrays.asList(event1));

        mockMvc.perform(get("/reports/yearly/1")
                        .param("startDate", "2025-01-01"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].humidity").value(60.0));
    }

    @Test
    void testGetCustomDateReport() throws Exception {
        LocalDateTime start = LocalDateTime.parse("2025-09-01T00:00:00");
        LocalDateTime end = LocalDateTime.parse("2025-09-10T23:59:59");

        when(reportService.getCustomDateReport(1L, start, end))
                .thenReturn(Arrays.asList(event1, event2));

        mockMvc.perform(get("/reports/custom/1")
                        .param("startDateTime", "2025-09-01T00:00:00")
                        .param("endDateTime", "2025-09-10T23:59:59"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[1].id").value(2));
    }
}
