
package com.klu.controller;

import java.util.List;

<<<<<<< HEAD
=======
import org.springframework.beans.factory.annotation.Autowired;
>>>>>>> 0483c3596cb34dec881b31f57e2c367c76dd026d
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.klu.entity.Resource;
<<<<<<< HEAD
import com.klu.service.ResourceService;
import jakarta.validation.Valid;
=======
import com.klu.service.ResourceService;
>>>>>>> 0483c3596cb34dec881b31f57e2c367c76dd026d

@RestController
@RequestMapping("/resources")
public class ResourceController {

<<<<<<< HEAD
    private final ResourceService resourceService;
    public ResourceController(ResourceService resourceService) { this.resourceService = resourceService; }

    // Add a new resource
    @PostMapping
    public ResponseEntity<Resource> createResource(@Valid @RequestBody Resource resource) {
=======
    @Autowired
    private ResourceService resourceService;

    // Add a new resource
    @PostMapping
    public ResponseEntity<Resource> createResource(@RequestBody Resource resource) {
>>>>>>> 0483c3596cb34dec881b31f57e2c367c76dd026d
        return new ResponseEntity<>(
            resourceService.createResource(resource),
            HttpStatus.CREATED
        );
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
<<<<<<< HEAD
            @Valid @RequestBody Resource resource) {
=======
            @RequestBody Resource resource) {
>>>>>>> 0483c3596cb34dec881b31f57e2c367c76dd026d
        return resourceService.updateResource(id, resource)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // Delete a resource
    @DeleteMapping("/{id}")
<<<<<<< HEAD
    public ResponseEntity<Void> deleteResource(@PathVariable Long id) {
=======
    public ResponseEntity<Void> deleteResource(@PathVariable Long id) {
>>>>>>> 0483c3596cb34dec881b31f57e2c367c76dd026d
        if (resourceService.getResourceById(id).isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        resourceService.deleteResource(id);
        return ResponseEntity.noContent().build();
<<<<<<< HEAD
    }

    // Used by Response Service after it has validated an emergency assignment.
    @PutMapping("/{id}/allocate")
    public ResponseEntity<Resource> allocateResource(@PathVariable Long id) {
        return resourceService.allocateResource(id).map(ResponseEntity::ok)
                .orElse(ResponseEntity.status(HttpStatus.CONFLICT).build());
    }

    @PutMapping("/{id}/release")
    public ResponseEntity<Resource> releaseResource(@PathVariable Long id) {
        return resourceService.releaseResource(id).map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
=======
    }
>>>>>>> 0483c3596cb34dec881b31f57e2c367c76dd026d
}
