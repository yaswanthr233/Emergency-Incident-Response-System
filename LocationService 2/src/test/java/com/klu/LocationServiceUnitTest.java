package com.klu;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.*;

import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.klu.entity.Location;
import com.klu.repository.LocationRepository;
import com.klu.service.LocationService;

@ExtendWith(MockitoExtension.class)
class LocationServiceUnitTest {
    @Mock private LocationRepository repository;
    @InjectMocks private LocationService service;

    @Test
    void updatesExistingLocationAndKeepsNotFoundDistinct() {
        Location existing = location(12.9, 77.5); existing.setId(3L);
        Location update = location(13.0, 77.6); update.setStatus("EN_ROUTE");
        when(repository.findById(3L)).thenReturn(Optional.of(existing));
        when(repository.save(existing)).thenReturn(existing);
        when(repository.findById(99L)).thenReturn(Optional.empty());

        assertThat(service.updateLocation(3L, update)).contains(existing);
        assertThat(existing.getLatitude()).isEqualTo(13.0);
        assertThat(service.updateLocation(99L, update)).isEmpty();
    }

    @Test
    void deletesOnlyExistingLocation() {
        when(repository.existsById(4L)).thenReturn(true);
        when(repository.existsById(5L)).thenReturn(false);

        assertThat(service.deleteLocation(4L)).isTrue();
        assertThat(service.deleteLocation(5L)).isFalse();
        verify(repository).deleteById(4L);
        verify(repository, never()).deleteById(5L);
    }

    private Location location(double latitude, double longitude) {
        Location location = new Location();
        location.setResourceId(1L); location.setIncidentId(2L);
        location.setLatitude(latitude); location.setLongitude(longitude); location.setStatus("RECORDED");
        return location;
    }
}
