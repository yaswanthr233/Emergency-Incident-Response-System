
package com.klu.controller;

import java.util.List;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.klu.entity.IncidentReport;
import com.klu.service.ReportService;

@RestController
@RequestMapping("/reports")
public class ReportController {

    private final ReportService reportService;

    public ReportController(ReportService reportService) {
        this.reportService = reportService;
    }

    @PostMapping
    public ResponseEntity<IncidentReport> createReport(
            @RequestBody IncidentReport report) {

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(reportService.createReport(report));
    }

    @GetMapping
    public ResponseEntity<List<IncidentReport>> getAllReports() {
        return ResponseEntity.ok(reportService.getAllReports());
    }

    @GetMapping("/summary")
    public ResponseEntity<Map<String, Object>> getSummary() {
        return ResponseEntity.ok(reportService.getSummary());
    }

    @GetMapping("/{id}")
    public ResponseEntity<IncidentReport> getReportById(
            @PathVariable Long id) {

        IncidentReport report = reportService.getReportById(id);

        return report == null
                ? ResponseEntity.notFound().build()
                : ResponseEntity.ok(report);
    }

    @GetMapping("/status/{status}")
    public ResponseEntity<List<IncidentReport>> getReportsByStatus(
            @PathVariable String status) {

        return ResponseEntity.ok(
                reportService.getReportsByStatus(status));
    }

    @PutMapping("/{id}")
    public ResponseEntity<IncidentReport> updateReport(
            @PathVariable Long id,
            @RequestBody IncidentReport updatedReport) {

        IncidentReport report =
                reportService.updateReport(id, updatedReport);

        return report == null
                ? ResponseEntity.notFound().build()
                : ResponseEntity.ok(report);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteReport(
            @PathVariable Long id) {

        return reportService.deleteReport(id)
                ? ResponseEntity.noContent().build()
                : ResponseEntity.notFound().build();
    }
}
