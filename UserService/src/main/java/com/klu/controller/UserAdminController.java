package com.klu.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.klu.dto.AdminCreateUserRequest;
import com.klu.dto.UpdateRoleRequest;
import com.klu.dto.UpdateStatusRequest;
import com.klu.dto.UserResponse;
import com.klu.service.UserAuthService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/auth/users")
@PreAuthorize("hasRole('ADMIN')")
public class UserAdminController {
    private final UserAuthService users;

    public UserAdminController(UserAuthService users) { this.users = users; }

    @GetMapping
    public List<UserResponse> all() { return users.getAllUsers(); }

    @GetMapping("/{id}")
    public UserResponse one(@PathVariable Long id) { return users.getUserById(id); }

    @PostMapping
    public ResponseEntity<UserResponse> create(@Valid @RequestBody AdminCreateUserRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(users.createByAdmin(request));
    }

    @PutMapping("/{id}/role")
    public UserResponse role(@PathVariable Long id, @Valid @RequestBody UpdateRoleRequest request) {
        return users.updateRole(id, request.getRole());
    }

    @PutMapping("/{id}/status")
    public UserResponse status(@PathVariable Long id, @Valid @RequestBody UpdateStatusRequest request) {
        return users.updateActive(id, request.getActive());
    }
}
