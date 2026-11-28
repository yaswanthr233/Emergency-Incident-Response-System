package com.klu.controller;

import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.klu.entity.Response;
<<<<<<< HEAD
import com.klu.service.ResponseService;
import jakarta.validation.Valid;
=======
import com.klu.service.ResponseService;
>>>>>>> 0483c3596cb34dec881b31f57e2c367c76dd026d

@RestController
@RequestMapping("/responses")
public class ResponseController {

    private final ResponseService service;

    public ResponseController(ResponseService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<Response> createResponse(
<<<<<<< HEAD
            @Valid @RequestBody Response response) {
=======
            @RequestBody Response response) {
>>>>>>> 0483c3596cb34dec881b31f57e2c367c76dd026d
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(service.createResponse(response));
    }

    @GetMapping
    public List<Response> getAllResponses() {
        return service.getAllResponses();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Response> getResponseById(
            @PathVariable Long id) {
        Response response = service.getResponseById(id);

        if (response == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Response> updateResponse(
            @PathVariable Long id,
<<<<<<< HEAD
            @Valid @RequestBody Response response) {
=======
            @RequestBody Response response) {
>>>>>>> 0483c3596cb34dec881b31f57e2c367c76dd026d
        Response updated = service.updateResponse(id, response);

        if (updated == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteResponse(
            @PathVariable Long id) {
        service.deleteResponse(id);
        return ResponseEntity.noContent().build();
    }
<<<<<<< HEAD
}
=======
}
>>>>>>> 0483c3596cb34dec881b31f57e2c367c76dd026d
