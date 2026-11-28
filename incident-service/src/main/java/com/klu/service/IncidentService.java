
package com.klu.service;

import java.util.List;
import java.util.Optional;

<<<<<<< HEAD
=======
import org.springframework.beans.factory.annotation.Autowired;
>>>>>>> 0483c3596cb34dec881b31f57e2c367c76dd026d
import org.springframework.stereotype.Service;

import com.klu.entity.Incident;
import com.klu.repository.IncidentRepository;

@Service
public class IncidentService {

<<<<<<< HEAD
    private final IncidentRepository incidentRepository;
    public IncidentService(IncidentRepository incidentRepository) { this.incidentRepository = incidentRepository; }
=======
    @Autowired
    private IncidentRepository incidentRepository;
>>>>>>> 0483c3596cb34dec881b31f57e2c367c76dd026d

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
<<<<<<< HEAD
    public Optional<Incident> updateIncidentStatus(Long id, String status) {
=======
    public Optional<Incident> updateIncidentStatus(Long id, String status) {
>>>>>>> 0483c3596cb34dec881b31f57e2c367c76dd026d
        Optional<Incident> incidentOptional = incidentRepository.findById(id);

        if (incidentOptional.isPresent()) {
            Incident incident = incidentOptional.get();
            incident.setStatus(status);
            return Optional.of(incidentRepository.save(incident));
        }

        return Optional.empty();
<<<<<<< HEAD
    }

    public Optional<Incident> updateIncident(Long id, Incident update) {
        return incidentRepository.findById(id).map(existing -> {
            existing.setTitle(update.getTitle()); existing.setType(update.getType());
            existing.setLocation(update.getLocation()); existing.setSeverity(update.getSeverity());
            existing.setDescription(update.getDescription());
            return incidentRepository.save(existing);
        });
    }

    // Delete incident
    public boolean deleteIncident(Long id) {
        if (!incidentRepository.existsById(id)) return false;
        incidentRepository.deleteById(id);
        return true;
=======
    }

    // Delete incident
    public void deleteIncident(Long id) {
        incidentRepository.deleteById(id);
>>>>>>> 0483c3596cb34dec881b31f57e2c367c76dd026d
    }
}
