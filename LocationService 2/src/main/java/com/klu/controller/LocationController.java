package com.klu.controller;
import com.klu.entity.Location;
import com.klu.service.LocationService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
<<<<<<< HEAD
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;
=======
import org.springframework.web.bind.annotation.*;
>>>>>>> 0483c3596cb34dec881b31f57e2c367c76dd026d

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
<<<<<<< HEAD
            @Valid @RequestBody Location location) {
=======
            @RequestBody Location location) {
>>>>>>> 0483c3596cb34dec881b31f57e2c367c76dd026d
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
<<<<<<< HEAD
    public List<Location> getLocationsByIncidentId(
            @PathVariable Long incidentId) {
        return locationService.getLocationsByIncidentId(incidentId);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Location> updateLocation(@PathVariable Long id,
            @Valid @RequestBody Location location) {
        return locationService.updateLocation(id, location)
                .map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }
=======
    public List<Location> getLocationsByIncidentId(
            @PathVariable Long incidentId) {
        return locationService.getLocationsByIncidentId(incidentId);
    }
>>>>>>> 0483c3596cb34dec881b31f57e2c367c76dd026d

    // Delete a location record
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteLocation(
            @PathVariable Long id) {
<<<<<<< HEAD
        return locationService.deleteLocation(id)
                ? ResponseEntity.noContent().build() : ResponseEntity.notFound().build();
=======
        locationService.deleteLocation(id);
        return ResponseEntity.noContent().build();
>>>>>>> 0483c3596cb34dec881b31f57e2c367c76dd026d
    }
}
