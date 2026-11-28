package com.klu.controller;
import com.klu.entity.Location;
import com.klu.service.LocationService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/locations")
public class LocationController {

    private final LocationService locationService;

    public LocationController(LocationService locationService) {
        this.locationService = locationService;
    }

    // Create a location record
    @PostMapping
    public ResponseEntity<Location> createLocation(
            @RequestBody Location location) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(locationService.saveLocation(location));
    }

    // Get all location records
    @GetMapping
    public List<Location> getAllLocations() {
        return locationService.getAllLocations();
    }

    // Get location by ID
    @GetMapping("/{id}")
    public ResponseEntity<Location> getLocationById(
            @PathVariable Long id) {
        return locationService.getLocationById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // Get locations by resource ID
    @GetMapping("/resource/{resourceId}")
    public List<Location> getLocationsByResourceId(
            @PathVariable Long resourceId) {
        return locationService.getLocationsByResourceId(resourceId);
    }

    // Get locations by incident ID
    @GetMapping("/incident/{incidentId}")
    public List<Location> getLocationsByIncidentId(
            @PathVariable Long incidentId) {
        return locationService.getLocationsByIncidentId(incidentId);
    }

    // Delete a location record
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteLocation(
            @PathVariable Long id) {
        locationService.deleteLocation(id);
        return ResponseEntity.noContent().build();
    }
}
