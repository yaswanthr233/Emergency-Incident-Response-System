
package com.klu.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.klu.entity.Incident;
import com.klu.repository.IncidentRepository;

@Service
public class IncidentService {

    private final IncidentRepository incidentRepository;

    public IncidentService(IncidentRepository incidentRepository) {
        this.incidentRepository = incidentRepository;
    }

    // Create a new incident
    public Incident createIncident(Incident incident) {

        if (incident.getStatus() == null || incident.getStatus().isBlank()) {
            incident.setStatus("REPORTED");
        }

        return incidentRepository.save(incident);
    }

    // Get all incidents
    public List<Incident> getAllIncidents() {
        return incidentRepository.findAll();
    }

    // Get incident by ID
    public Optional<Incident> getIncidentById(Long id) {
        return incidentRepository.findById(id);
    }

    // Update incident status
    public Optional<Incident> updateIncidentStatus(Long id, String status) {

        Optional<Incident> incidentOptional =
                incidentRepository.findById(id);

        if (incidentOptional.isPresent()) {
            Incident incident = incidentOptional.get();
            incident.setStatus(status);

            return Optional.of(incidentRepository.save(incident));
        }

        return Optional.empty();
    }

    // Update incident details
    public Optional<Incident> updateIncident(Long id, Incident update) {

        return incidentRepository.findById(id).map(existing -> {

            existing.setTitle(update.getTitle());
            existing.setType(update.getType());
            existing.setLocation(update.getLocation());
            existing.setSeverity(update.getSeverity());
            existing.setDescription(update.getDescription());

            return incidentRepository.save(existing);
        });
    }

    // Delete incident
    public boolean deleteIncident(Long id) {

        if (!incidentRepository.existsById(id)) {
            return false;
        }

        incidentRepository.deleteById(id);
        return true;
    }
}
