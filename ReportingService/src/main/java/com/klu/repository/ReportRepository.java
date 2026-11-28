
package com.klu.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.klu.entity.IncidentReport;

public interface ReportRepository
        extends JpaRepository<IncidentReport, Long> {

    List<IncidentReport> findByStatusIgnoreCase(String status);

    long countByStatusIgnoreCase(String status);
}
