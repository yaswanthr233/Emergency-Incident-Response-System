package com.klu;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.*;

import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.klu.entity.Resource;
import com.klu.repository.ResourceRepository;
import com.klu.service.ResourceService;

@ExtendWith(MockitoExtension.class)
class ResourceServiceUnitTest {
    @Mock private ResourceRepository repository;
    @InjectMocks private ResourceService service;

    @Test
    void allocatesAndReleasesAvailableResource() {
        Resource resource = resource(2, "AVAILABLE");
        when(repository.findById(1L)).thenReturn(Optional.of(resource));
        when(repository.save(any(Resource.class))).thenAnswer(invocation -> invocation.getArgument(0));

        assertThat(service.allocateResource(1L)).contains(resource);
        assertThat(resource.getQuantity()).isEqualTo(1);
        assertThat(service.releaseResource(1L)).contains(resource);
        assertThat(resource.getQuantity()).isEqualTo(2);
        assertThat(resource.getStatus()).isEqualTo("AVAILABLE");
    }

    @Test
    void rejectsNegativeQuantityAndUnavailableAllocation() {
        assertThatThrownBy(() -> service.createResource(resource(-1, "AVAILABLE")))
                .isInstanceOf(IllegalArgumentException.class);
        when(repository.findById(2L)).thenReturn(Optional.of(resource(0, "ALLOCATED")));
        assertThat(service.allocateResource(2L)).isEmpty();
    }

    private Resource resource(int quantity, String status) {
        Resource resource = new Resource();
        resource.setName("Ambulance"); resource.setType("VEHICLE");
        resource.setLocation("Station"); resource.setQuantity(quantity); resource.setStatus(status);
        return resource;
    }
}
