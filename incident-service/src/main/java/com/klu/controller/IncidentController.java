
package com.klu.controller;

import java.util.List;
import java.util.Map;

<<<<<<< HEAD
=======
import org.springframework.beans.factory.annotation.Autowired;
>>>>>>> 0483c3596cb34dec881b31f57e2c367c76dd026d
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.klu.entity.Incident;
<<<<<<< HEAD
import com.klu.service.IncidentService;
import jakarta.validation.Valid;
=======
import com.klu.service.IncidentService;
>>>>>>> 0483c3596cb34dec881b31f57e2c367c76dd026d

@RestController
@RequestMapping("/incidents")
public class IncidentController {

<<<<<<< HEAD
    private final IncidentService incidentService;
    public IncidentController(IncidentService incidentService) { this.incidentService = incidentService; }

    // Create a new incident
    @PostMapping
    public ResponseEntity<Incident> createIncident(@Valid @RequestBody Incident incident) {
        Incident savedIncident = incidentService.createIncident(incident);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedIncident);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Incident> updateIncident(@PathVariable Long id, @Valid @RequestBody Incident incident) {
        return incidentService.updateIncident(id, incident).map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }
=======
    @Autowired
    private IncidentService incidentService;

    // Create a new incident
    @PostMapping
    public ResponseEntity<Incident> createIncident(@RequestBody Incident incident) {
        Incident savedIncident = incidentService.createIncident(incident);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedIncident);
    }
>>>>>>> 0483c3596cb34dec881b31f57e2c367c76dd026d

    // Get all incidents
    @GetMapping
    public ResponseEntity<List<Incident>> getAllIncidents() {
        return ResponseEntity.ok(incidentService.getAllIncidents());
    }

    // Get incident by ID
    @GetMapping("/{id}")
    public ResponseEntity<Incident> getIncidentById(@PathVariable Long id) {
        return incidentService.getIncidentById(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    // Update incident status
    @PutMapping("/{id}/status")
    public ResponseEntity<Incident> updateIncidentStatus(
            @PathVariable Long id,
            @RequestBody Map<String, String> request) {

        String status = request.get("status");

        if (status == null || status.isBlank()) {
            return ResponseEntity.badRequest().build();
        }

        return incidentService.updateIncidentStatus(id, status)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    // Delete incident
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteIncident(@PathVariable Long id) {
<<<<<<< HEAD
        return incidentService.deleteIncident(id) ? ResponseEntity.noContent().build()
                : ResponseEntity.notFound().build();
=======
        incidentService.deleteIncident(id);
        return ResponseEntity.noContent().build();
>>>>>>> 0483c3596cb34dec881b31f57e2c367c76dd026d
    }
}
