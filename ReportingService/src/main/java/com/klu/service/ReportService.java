
package com.klu.service;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;

import com.klu.entity.IncidentReport;
import com.klu.repository.ReportRepository;

@Service
public class ReportService {

    private final ReportRepository reportRepository;

    public ReportService(ReportRepository reportRepository) {
        this.reportRepository = reportRepository;
    }

    public IncidentReport createReport(IncidentReport report) {
        return reportRepository.save(report);
    }

    public List<IncidentReport> getAllReports() {
        return reportRepository.findAll();
    }

    public IncidentReport getReportById(Long id) {
        return reportRepository.findById(id).orElse(null);
    }

    public List<IncidentReport> getReportsByStatus(String status) {
        return reportRepository.findByStatusIgnoreCase(status);
    }

    public IncidentReport updateReport(
            Long id, IncidentReport updatedReport) {

        return reportRepository.findById(id)
                .map(report -> {
                    report.setTitle(updatedReport.getTitle());
                    report.setDescription(updatedReport.getDescription());
                    report.setStatus(updatedReport.getStatus());
                    report.setIncidentType(updatedReport.getIncidentType());
                    report.setLocation(updatedReport.getLocation());

                    return reportRepository.save(report);
                })
                .orElse(null);
    }

    public boolean deleteReport(Long id) {
        if (!reportRepository.existsById(id)) {
            return false;
        }

        reportRepository.deleteById(id);
        return true;
    }

    public Map<String, Object> getSummary() {
        Map<String, Object> summary = new LinkedHashMap<>();

        summary.put("totalReports", reportRepository.count());
        summary.put("openReports",
                reportRepository.countByStatusIgnoreCase("OPEN"));
        summary.put("inProgressReports",
                reportRepository.countByStatusIgnoreCase("IN_PROGRESS"));
        summary.put("resolvedReports",
                reportRepository.countByStatusIgnoreCase("RESOLVED"));
        summary.put("closedReports",
                reportRepository.countByStatusIgnoreCase("CLOSED"));

        return summary;
    }
}
