package com.klu.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

public class UpdateRoleRequest {

    @NotBlank(message = "Role is required")
    @Pattern(regexp = "(?i)USER|ADMIN", message = "Role must be USER or ADMIN")
    private String role;

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }
}
