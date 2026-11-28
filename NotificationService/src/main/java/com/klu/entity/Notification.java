
package com.klu.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
<<<<<<< HEAD
import jakarta.persistence.Table;
import jakarta.persistence.Column;
=======
import jakarta.persistence.Table;
>>>>>>> 0483c3596cb34dec881b31f57e2c367c76dd026d

@Entity
@Table(name = "notifications")
public class Notification {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

<<<<<<< HEAD
    private Long incidentId;

    private Long responseId;

    @Column(columnDefinition = "TEXT")
    private String message;

    private String subject;

    @Column(length = 2000)
    private String errorMessage;
=======
    private Long incidentId;

    private String message;
>>>>>>> 0483c3596cb34dec881b31f57e2c367c76dd026d

    private String recipient;

    private String type;

    private String status;

<<<<<<< HEAD
    private LocalDateTime createdAt;

    private LocalDateTime sentAt;

    private Integer retryCount = 0;
=======
    private LocalDateTime createdAt;
>>>>>>> 0483c3596cb34dec881b31f57e2c367c76dd026d

    public Notification() {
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

<<<<<<< HEAD
    public void setIncidentId(Long incidentId) {
        this.incidentId = incidentId;
    }

    public Long getResponseId() { return responseId; }
    public void setResponseId(Long responseId) { this.responseId = responseId; }
=======
    public void setIncidentId(Long incidentId) {
        this.incidentId = incidentId;
    }
>>>>>>> 0483c3596cb34dec881b31f57e2c367c76dd026d

    public String getMessage() {
        return message;
    }

<<<<<<< HEAD
    public void setMessage(String message) {
        this.message = message;
    }
    public String getSubject() { return subject; }
    public void setSubject(String subject) { this.subject = subject; }
    public String getErrorMessage() { return errorMessage; }
    public void setErrorMessage(String errorMessage) { this.errorMessage = errorMessage; }
=======
    public void setMessage(String message) {
        this.message = message;
    }
>>>>>>> 0483c3596cb34dec881b31f57e2c367c76dd026d

    public String getRecipient() {
        return recipient;
    }

    public void setRecipient(String recipient) {
        this.recipient = recipient;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

<<<<<<< HEAD
    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
    public LocalDateTime getSentAt() { return sentAt; }
    public void setSentAt(LocalDateTime sentAt) { this.sentAt = sentAt; }
    public Integer getRetryCount() { return retryCount; }
    public void setRetryCount(Integer retryCount) { this.retryCount = retryCount; }
}
=======
    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}
>>>>>>> 0483c3596cb34dec881b31f57e2c367c76dd026d
