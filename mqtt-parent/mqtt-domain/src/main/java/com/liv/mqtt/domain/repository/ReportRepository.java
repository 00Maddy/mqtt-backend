package com.liv.mqtt.domain.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.liv.mqtt.domain.entity.Report;

@Repository
public interface ReportRepository extends JpaRepository<Report, Long> {
}

