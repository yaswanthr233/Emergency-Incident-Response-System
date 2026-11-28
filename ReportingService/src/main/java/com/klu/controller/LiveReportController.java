
package com.klu.controller;

import java.util.List;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestClientException;

import com.klu.service.LiveReportService;

@RestController
@RequestMapping("/reports/incidents")
public class LiveReportController {

    private final LiveReportService liveReportService;

    public LiveReportController(LiveReportService liveReportService) {
        this.liveReportService = liveReportService;
    }

    @GetMapping
    public ResponseEntity<?> getAllIncidents() {
        try {
            List<Map<String, Object>> incidents =
                    liveReportService.getAllIncidents();
            return ResponseEntity.ok(incidents);
        } catch (RestClientException exception) {
            return ResponseEntity.status(HttpStatus.SERVICE_UNAVAILABLE)
                    .body(Map.of(
                            "error", "IncidentService is unavailable",
                            "message", "Could not retrieve incidents"
                    ));
        }
    }

    @GetMapping("/summary")
    public ResponseEntity<?> getIncidentSummary() {
        try {
            return ResponseEntity.ok(
                    liveReportService.getIncidentSummary());
        } catch (RestClientException exception) {
            return ResponseEntity.status(HttpStatus.SERVICE_UNAVAILABLE)
                    .body(Map.of(
                            "error", "IncidentService is unavailable",
                            "message", "Could not generate incident summary"
                    ));
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getIncidentById(@PathVariable Long id) {
        try {
            Map<String, Object> incident =
                    liveReportService.getIncidentById(id);

            if (incident == null) {
                return ResponseEntity.notFound().build();
            }

            return ResponseEntity.ok(incident);
        } catch (RestClientException exception) {
            return ResponseEntity.status(HttpStatus.SERVICE_UNAVAILABLE)
                    .body(Map.of(
                            "error", "IncidentService is unavailable",
                            "message", "Could not retrieve the incident"
                    ));
        }
    }
}
