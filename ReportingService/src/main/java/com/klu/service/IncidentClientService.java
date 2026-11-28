
package com.klu.service;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.client.loadbalancer.LoadBalanced;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationToken;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientException;

@Service
public class IncidentClientService {

    private final RestClient restClient;

    public IncidentClientService(
            @LoadBalanced RestClient.Builder restClientBuilder,
            @Value("${incident.service.url}") String incidentServiceUrl) {

        this.restClient = restClientBuilder
                .baseUrl(incidentServiceUrl)
                .build();
    }

    public List<Map<String, Object>> getAllIncidents() {

        List<Map<String, Object>> incidents = restClient.get()
                .uri("/incidents")
                .headers(headers -> addCurrentBearer(headers))
                .retrieve()
                .body(new ParameterizedTypeReference<
                        List<Map<String, Object>>>() {});

        return incidents == null ? List.of() : incidents;
    }

    public Map<String, Object> getIncidentById(Long id) {

        try {
            return restClient.get()
                    .uri("/incidents/{id}", id)
                    .headers(headers -> addCurrentBearer(headers))
                    .retrieve()
                    .body(new ParameterizedTypeReference<
                            Map<String, Object>>() {});

        } catch (org.springframework.web.client.HttpClientErrorException.NotFound e) {
            return null;
        }
    }

    // Forward the current user's JWT to IncidentService
    private void addCurrentBearer(
            org.springframework.http.HttpHeaders headers) {

        Authentication authentication =
                SecurityContextHolder.getContext().getAuthentication();

        if (authentication instanceof JwtAuthenticationToken jwtAuthentication) {
            headers.setBearerAuth(
                    jwtAuthentication.getToken().getTokenValue());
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
