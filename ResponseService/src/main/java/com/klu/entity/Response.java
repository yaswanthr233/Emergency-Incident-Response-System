package com.klu.entity;

<<<<<<< HEAD
import java.time.LocalDateTime;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
=======
import java.time.LocalDateTime;
import jakarta.persistence.*;
>>>>>>> 0483c3596cb34dec881b31f57e2c367c76dd026d

@Entity
@Table(name = "responses")
public class Response {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

<<<<<<< HEAD
    @NotNull private Long incidentId;
    @NotNull private Long resourceId;
    @NotBlank private String assignedTeam;
    @NotBlank @Email private String recipientEmail;
=======
    private Long incidentId;
    private Long resourceId;
    private String assignedTeam;
>>>>>>> 0483c3596cb34dec881b31f57e2c367c76dd026d
    private String status;
    private LocalDateTime createdAt;

    public Response() {
    }

    @PrePersist
    public void prePersist() {
        if (createdAt == null) {
            createdAt = LocalDateTime.now();
        }
        if (status == null) {
            status = "PENDING";
        }
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getIncidentId() {
        return incidentId;
    }

    public void setIncidentId(Long incidentId) {
        this.incidentId = incidentId;
    }

    public Long getResourceId() {
        return resourceId;
    }

    public void setResourceId(Long resourceId) {
        this.resourceId = resourceId;
    }

    public String getAssignedTeam() {
        return assignedTeam;
    }

<<<<<<< HEAD
    public void setAssignedTeam(String assignedTeam) {
        this.assignedTeam = assignedTeam;
    }
    public String getRecipientEmail() { return recipientEmail; }
    public void setRecipientEmail(String recipientEmail) { this.recipientEmail = recipientEmail; }
=======
    public void setAssignedTeam(String assignedTeam) {
        this.assignedTeam = assignedTeam;
    }
>>>>>>> 0483c3596cb34dec881b31f57e2c367c76dd026d

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
<<<<<<< HEAD
}
=======
}
>>>>>>> 0483c3596cb34dec881b31f57e2c367c76dd026d
