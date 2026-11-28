
package com.klu.service;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientException;

@Service
public class IncidentClientService {

    private final RestClient restClient;

    public IncidentClientService(
            @Value("${incident.service.url}") String incidentServiceUrl) {

        this.restClient = RestClient.create(incidentServiceUrl);
    }

    public List<Map<String, Object>> getAllIncidents() {
        List<Map<String, Object>> incidents = restClient.get()
                .uri("/incidents")
                .retrieve()
                .body(new ParameterizedTypeReference<
                        List<Map<String, Object>>>() {});

        return incidents == null ? List.of() : incidents;
    }

    public Map<String, Object> getIncidentById(Long id) {
        try {
            return restClient.get()
                    .uri("/incidents/{id}", id)
                    .retrieve()
                    .body(new ParameterizedTypeReference<
                            Map<String, Object>>() {});
        } catch (org.springframework.web.client.HttpClientErrorException.NotFound e) {
            return null;
        }
    }

    public boolean isIncidentServiceAvailable() {
        try {
            getAllIncidents();
            return true;
        } catch (RestClientException e) {
            return false;
        }
    }
}
