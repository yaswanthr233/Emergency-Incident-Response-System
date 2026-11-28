
package com.klu.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.klu.entity.Resource;
import com.klu.service.ResourceService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/resources")
public class ResourceController {

    private final ResourceService resourceService;

    public ResourceController(ResourceService resourceService) {
        this.resourceService = resourceService;
    }

    // Add a new resource
    @PostMapping
    public ResponseEntity<Resource> createResource(
            @Valid @RequestBody Resource resource) {

        return new ResponseEntity<>(
                resourceService.createResource(resource),
                HttpStatus.CREATED);
    }

    // Get all resources
    @GetMapping
    public List<Resource> getAllResources() {
        return resourceService.getAllResources();
    }

    // Get a resource by ID
    @GetMapping("/{id}")
    public ResponseEntity<Resource> getResourceById(@PathVariable Long id) {
        return resourceService.getResourceById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // Update resource details
    @PutMapping("/{id}")
    public ResponseEntity<Resource> updateResource(
            @PathVariable Long id,
            @Valid @RequestBody Resource resource) {

        return resourceService.updateResource(id, resource)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // Delete a resource
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteResource(@PathVariable Long id) {

        if (resourceService.getResourceById(id).isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        resourceService.deleteResource(id);
        return ResponseEntity.noContent().build();
    }

    // Allocate a resource
    @PutMapping("/{id}/allocate")
    public ResponseEntity<Resource> allocateResource(@PathVariable Long id) {

        return resourceService.allocateResource(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.status(HttpStatus.CONFLICT).build());
    }

    // Release a resource
    @PutMapping("/{id}/release")
    public ResponseEntity<Resource> releaseResource(@PathVariable Long id) {

        return resourceService.releaseResource(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
}
