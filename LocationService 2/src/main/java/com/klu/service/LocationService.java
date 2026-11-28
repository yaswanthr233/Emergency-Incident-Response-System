
package com.klu.service;

import com.klu.entity.Location;
import com.klu.repository.LocationRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class LocationService {

    private final LocationRepository locationRepository;

    public LocationService(LocationRepository locationRepository) {
        this.locationRepository = locationRepository;
    }

    // Save a new location
    public Location saveLocation(Location location) {
        return locationRepository.save(location);
    }

    // Get all locations
    public List<Location> getAllLocations() {
        return locationRepository.findAll();
    }

    // Get location by ID
    public Optional<Location> getLocationById(Long id) {
        return locationRepository.findById(id);
    }

    // Get locations by resource ID
    public List<Location> getLocationsByResourceId(Long resourceId) {
        return locationRepository.findByResourceId(resourceId);
    }

    // Get locations by incident ID
    public List<Location> getLocationsByIncidentId(Long incidentId) {
        return locationRepository.findByIncidentId(incidentId);
    }

    // Delete location by ID
    public void deleteLocation(Long id) {
        locationRepository.deleteById(id);
    }
}
