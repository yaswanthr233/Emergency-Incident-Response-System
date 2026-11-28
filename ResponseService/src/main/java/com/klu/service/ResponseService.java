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