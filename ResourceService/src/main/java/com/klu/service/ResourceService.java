
package com.klu.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.klu.entity.Resource;
import com.klu.repository.ResourceRepository;

@Service
public class ResourceService {

    private final ResourceRepository resourceRepository;
    public ResourceService(ResourceRepository resourceRepository) { this.resourceRepository = resourceRepository; }

    // Add a new resource
    public Resource createResource(Resource resource) {
        validateResource(resource);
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
        validateResource(updatedResource);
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

    @Transactional
    public Optional<Resource> allocateResource(Long id) {
        return resourceRepository.findById(id).filter(resource ->
                "AVAILABLE".equalsIgnoreCase(resource.getStatus())
                && resource.getQuantity() != null && resource.getQuantity() > 0)
                .map(resource -> {
                    resource.setQuantity(resource.getQuantity() - 1);
                    resource.setStatus(resource.getQuantity() == 0 ? "ALLOCATED" : "AVAILABLE");
                    return resourceRepository.save(resource);
                });
    }

    @Transactional
    public Optional<Resource> releaseResource(Long id) {
        return resourceRepository.findById(id).map(resource -> {
            resource.setQuantity((resource.getQuantity() == null ? 0 : resource.getQuantity()) + 1);
            resource.setStatus("AVAILABLE");
            return resourceRepository.save(resource);
        });
    }

    private void validateResource(Resource resource) {
        if (resource.getQuantity() == null || resource.getQuantity() < 0) {
            throw new IllegalArgumentException("Resource quantity must be zero or greater");
        }
        if (resource.getStatus() != null && !resource.getStatus().isBlank()
                && !("AVAILABLE".equalsIgnoreCase(resource.getStatus())
                        || "ALLOCATED".equalsIgnoreCase(resource.getStatus())
                        || "UNAVAILABLE".equalsIgnoreCase(resource.getStatus()))) {
            throw new IllegalArgumentException("Resource status must be AVAILABLE, ALLOCATED, or UNAVAILABLE");
        }
    }
}
