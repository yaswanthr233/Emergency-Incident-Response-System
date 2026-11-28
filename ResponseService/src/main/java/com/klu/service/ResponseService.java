<<<<<<< HEAD
package com.klu.service;

import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientException;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationToken;
import java.util.Map;
import java.util.Locale;
import com.klu.entity.Response;
import com.klu.repository.ResponseRepository;

@Service
public class ResponseService {

    private final ResponseRepository repository;
    private final RestClient restClient;

    public ResponseService(ResponseRepository repository, RestClient.Builder loadBalancedRestClientBuilder) {
        this.repository = repository;
        this.restClient = loadBalancedRestClientBuilder.build();
    }

    public Response createResponse(Response response) {
        response.setRecipientEmail(response.getRecipientEmail().trim().toLowerCase(Locale.ROOT));
        Map<?, ?> incident = get("http://incident-service/incidents/{id}", response.getIncidentId());
        get("http://resource-service/resources/{id}", response.getResourceId());
        // Resource service makes the availability decision atomically before we persist assignment.
        try {
            restClient.put().uri("http://resource-service/resources/{id}/allocate", response.getResourceId())
                    .headers(headers -> addCurrentBearer(headers))
                    .retrieve().toBodilessEntity();
        } catch (RestClientException ex) {
            throw new IllegalStateException("Resource is unavailable or allocation failed", ex);
        }
        try {
            Response saved = repository.save(response);
            saved.setStatus(sendAssignmentNotification(saved, incident));
            return repository.save(saved);
        } catch (RuntimeException ex) {
            // Compensation keeps one failed response from permanently reserving a resource.
            try {
                restClient.put().uri("http://resource-service/resources/{id}/release", response.getResourceId())
                        .headers(headers -> addCurrentBearer(headers))
                        .retrieve().toBodilessEntity();
            } catch (RestClientException ignored) { }
            throw ex;
        }
    }

    public List<Response> getAllResponses() {
        return repository.findAll();
    }

    public Response getResponseById(Long id) {
        return repository.findById(id).orElse(null);
    }

    public Response updateResponse(Long id, Response updatedResponse) {
        Response response = repository.findById(id).orElse(null);

        if (response != null) {
            response.setIncidentId(updatedResponse.getIncidentId());
            response.setResourceId(updatedResponse.getResourceId());
            response.setAssignedTeam(updatedResponse.getAssignedTeam());
            response.setRecipientEmail(updatedResponse.getRecipientEmail());
            response.setStatus(updatedResponse.getStatus());

            return repository.save(response);
        }

        return null;
    }

    public void deleteResponse(Long id) {
        Response response = repository.findById(id).orElse(null);
        if (response == null) return;
        repository.delete(response);
        if (response.getResourceId() != null) {
            try {
                restClient.put().uri("http://resource-service/resources/{id}/release", response.getResourceId())
                        .headers(headers -> addCurrentBearer(headers))
                        .retrieve().toBodilessEntity();
            } catch (RestClientException ignored) { }
        }
    }

    private Map<?, ?> get(String url, Long id) {
        if (id == null) throw new IllegalArgumentException("incidentId and resourceId are required");
        try {
            Map<?, ?> value = restClient.get().uri(url, id)
                    .headers(headers -> addCurrentBearer(headers))
                    .retrieve().body(Map.class);
            if (value == null) throw new IllegalArgumentException("Referenced record does not exist");
            return value;
        } catch (RestClientException ex) {
            throw new IllegalStateException("Required downstream service is unavailable or returned no record", ex);
        }
    }

    private String sendAssignmentNotification(Response response, Map<?, ?> incident) {
        String type = value(incident, "type", "Emergency");
        String location = value(incident, "location", "Unknown");
        String severity = value(incident, "severity", "Unknown");
        String body = "Dear Response Team,\n\nA new emergency response assignment has been created.\n\n"
                + "Incident ID: " + response.getIncidentId() + "\nIncident Type: " + type
                + "\nIncident Location: " + location + "\nSeverity: " + severity
                + "\nAssigned Resource ID: " + response.getResourceId()
                + "\nAssigned Team: " + response.getAssignedTeam() + "\nResponse ID: " + response.getId()
                + "\n\nPlease take the necessary action.\n\nRegards,\nEmergency Incident Response System";
        Map<String, Object> request = Map.of(
                "incidentId", response.getIncidentId(), "responseId", response.getId(),
                "recipient", response.getRecipientEmail() == null ? "" : response.getRecipientEmail(),
                "subject", "Emergency Response Team Assigned", "message", body, "type", "EMAIL");
        try {
            Map<?, ?> notification = restClient.post().uri("http://notification-service/notifications")
                    .headers(headers -> addCurrentBearer(headers))
                    .body(request).retrieve().body(Map.class);
            Object status = notification == null ? null : notification.get("status");
            return "SENT".equalsIgnoreCase(String.valueOf(status)) ? "SENT" : "FAILED";
        } catch (RestClientException ignored) {
            // The saved assignment is intentionally retained; notification delivery can be retried.
            return "UNAVAILABLE";
        }
    }


    private void addCurrentBearer(org.springframework.http.HttpHeaders headers) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication instanceof JwtAuthenticationToken jwtAuthentication) {
            headers.setBearerAuth(jwtAuthentication.getToken().getTokenValue());
        }
    }

    private String value(Map<?, ?> values, String key, String fallback) {
        Object value = values.get(key);
        return value == null ? fallback : String.valueOf(value);
    }
}
=======
package com.klu.service;

import java.util.List;
import org.springframework.stereotype.Service;
import com.klu.entity.Response;
import com.klu.repository.ResponseRepository;

@Service
public class ResponseService {

    private final ResponseRepository repository;

    public ResponseService(ResponseRepository repository) {
        this.repository = repository;
    }

    public Response createResponse(Response response) {
        return repository.save(response);
    }

    public List<Response> getAllResponses() {
        return repository.findAll();
    }

    public Response getResponseById(Long id) {
        return repository.findById(id).orElse(null);
    }

    public Response updateResponse(Long id, Response updatedResponse) {
        Response response = repository.findById(id).orElse(null);

        if (response != null) {
            response.setIncidentId(updatedResponse.getIncidentId());
            response.setResourceId(updatedResponse.getResourceId());
            response.setAssignedTeam(updatedResponse.getAssignedTeam());
            response.setStatus(updatedResponse.getStatus());

            return repository.save(response);
        }

        return null;
    }

    public void deleteResponse(Long id) {
        repository.deleteById(id);
    }
}
>>>>>>> 0483c3596cb34dec881b31f57e2c367c76dd026d
