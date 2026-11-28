
package com.klu.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.klu.entity.Resource;
import com.klu.repository.ResourceRepository;

@Service
public class ResourceService {

    @Autowired
    private ResourceRepository resourceRepository;

    // Add a new resource
    public Resource createResource(Resource resource) {
        if (resource.getStatus() == null || resource.getStatus().isBlank()) {
            resource.setStatus("AVAILABLE");
        }
        return resourceRepository.save(resource);
    }

    // Get all resources
    public List<Resource> getAllResources() {
        return resourceRepository.findAll();
    }

    // Get a resource by ID
    public Optional<Resource> getResourceById(Long id) {
        return resourceRepository.findById(id);
    }

    // Update resource details
    public Optional<Resource> updateResource(Long id, Resource updatedResource) {
        return resourceRepository.findById(id).map(resource -> {
            resource.setName(updatedResource.getName());
            resource.setType(updatedResource.getType());
            resource.setLocation(updatedResource.getLocation());
            resource.setQuantity(updatedResource.getQuantity());
            resource.setStatus(updatedResource.getStatus());
            return resourceRepository.save(resource);
        });
    }

    // Delete a resource
    public void deleteResource(Long id) {
        resourceRepository.deleteById(id);
    }
}
