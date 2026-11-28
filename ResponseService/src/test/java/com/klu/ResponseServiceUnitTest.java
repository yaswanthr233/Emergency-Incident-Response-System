package com.klu;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.*;

import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.web.client.RestClient;

import com.klu.entity.Response;
import com.klu.repository.ResponseRepository;
import com.klu.service.ResponseService;

@ExtendWith(MockitoExtension.class)
class ResponseServiceUnitTest {
    @Mock private ResponseRepository repository;
    @Mock private RestClient.Builder restClientBuilder;
    @Mock private RestClient restClient;

    @Test
    void retrievesAndUpdatesExistingResponse() {
        Response existing = response("PENDING");
        Response update = response("IN_PROGRESS");
        when(restClientBuilder.build()).thenReturn(restClient);
        when(repository.findById(1L)).thenReturn(Optional.of(existing));
        when(repository.save(existing)).thenReturn(existing);

        ResponseService service = new ResponseService(repository, restClientBuilder);
        assertThat(service.getResponseById(1L)).isSameAs(existing);
        assertThat(service.updateResponse(1L, update)).isSameAs(existing);
        assertThat(existing.getStatus()).isEqualTo("IN_PROGRESS");
        assertThat(existing.getRecipientEmail()).isEqualTo("team@example.test");
    }

    @Test
    void returnsNullAndDoesNothingForMissingResponse() {
        when(restClientBuilder.build()).thenReturn(restClient);
        when(repository.findById(99L)).thenReturn(Optional.empty());

        ResponseService service = new ResponseService(repository, restClientBuilder);
        assertThat(service.getResponseById(99L)).isNull();
        assertThat(service.updateResponse(99L, response("PENDING"))).isNull();
        service.deleteResponse(99L);
        verify(repository, never()).delete(any(Response.class));
    }

    private Response response(String status) {
        Response response = new Response();
        response.setIncidentId(1L); response.setResourceId(2L);
        response.setAssignedTeam("Alpha"); response.setRecipientEmail("team@example.test");
        response.setStatus(status);
        return response;
    }
}
