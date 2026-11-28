
package com.klu.service;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TreeMap;

import org.springframework.stereotype.Service;

@Service
public class LiveReportService {

    private final IncidentClientService incidentClientService;

    public LiveReportService(
            IncidentClientService incidentClientService) {
        this.incidentClientService = incidentClientService;
    }

    public List<Map<String, Object>> getAllIncidents() {
        return incidentClientService.getAllIncidents();
    }

    public Map<String, Object> getIncidentById(Long id) {
        return incidentClientService.getIncidentById(id);
    }

    public Map<String, Object> getIncidentSummary() {
        List<Map<String, Object>> incidents =
                incidentClientService.getAllIncidents();

        Map<String, Long> statusCounts = new TreeMap<>();

        for (Map<String, Object> incident : incidents) {
            Object value = incident.get("status");

            String status = value == null
                    ? "UNKNOWN"
                    : value.toString().trim().toUpperCase(Locale.ROOT);

            if (status.isEmpty()) {
                status = "UNKNOWN";
            }

            statusCounts.merge(status, 1L, Long::sum);
        }

        Map<String, Object> summary = new LinkedHashMap<>();
        summary.put("source", "IncidentService");
        summary.put("totalIncidents", incidents.size());
        summary.put("incidentsByStatus", statusCounts);

        return summary;
    }

    public Map<String, Object> getIncidentServiceStatus() {
        boolean available =
                incidentClientService.isIncidentServiceAvailable();

        Map<String, Object> result = new LinkedHashMap<>();
        result.put("service", "IncidentService");
        result.put("available", available);

        return result;
    }
}
