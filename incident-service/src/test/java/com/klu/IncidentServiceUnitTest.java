package com.klu;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.*;

import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.klu.entity.Incident;
import com.klu.repository.IncidentRepository;
import com.klu.service.IncidentService;

@ExtendWith(MockitoExtension.class)
class IncidentServiceUnitTest {
    @Mock private IncidentRepository repository;
    @InjectMocks private IncidentService service;

    @Test
    void createsIncidentWithDefaultReportedStatus() {
        Incident incident = incident("Fire");
        when(repository.save(incident)).thenAnswer(invocation -> invocation.getArgument(0));

        Incident result = service.createIncident(incident);

        assertThat(result.getStatus()).isEqualTo("REPORTED");
        verify(repository).save(incident);
    }

    @Test
    void updatesExistingAndDoesNotDeleteMissingIncident() {
        Incident existing = incident("Flood"); existing.setId(4L);
        Incident update = incident("Storm");
        when(repository.findById(4L)).thenReturn(Optional.of(existing));
        when(repository.save(existing)).thenReturn(existing);
        when(repository.existsById(99L)).thenReturn(false);

        assertThat(service.updateIncident(4L, update)).contains(existing);
        assertThat(existing.getTitle()).isEqualTo("Storm");
        assertThat(service.deleteIncident(99L)).isFalse();
        verify(repository, never()).deleteById(99L);
    }

    @Test
    void returnsAllAndMissingIncidentAsExpected() {
        when(repository.findAll()).thenReturn(List.of(incident("Fire")));
        when(repository.findById(7L)).thenReturn(Optional.empty());

        assertThat(service.getAllIncidents()).hasSize(1);
        assertThat(service.getIncidentById(7L)).isEmpty();
    }

    private Incident incident(String title) {
        Incident incident = new Incident();
        incident.setTitle(title); incident.setType("Emergency");
        incident.setLocation("Campus"); incident.setSeverity("HIGH");
        incident.setDescription("Test incident");
        return incident;
    }
}
