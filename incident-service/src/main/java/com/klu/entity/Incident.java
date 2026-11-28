package com.klu.entity;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
<<<<<<< HEAD
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
=======
import jakarta.persistence.Id;
>>>>>>> 0483c3596cb34dec881b31f57e2c367c76dd026d

@Entity
public class Incident {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

<<<<<<< HEAD
    @NotBlank @Size(max = 200) private String title;
    @NotBlank @Size(max = 100) private String type;
    @NotBlank @Size(max = 300) private String location;
    @NotBlank @Size(max = 50) private String severity;
    @NotBlank @Size(max = 4000) private String description;
=======
    private String title;
    private String type;
    private String location;
    private String severity;
    private String description;
>>>>>>> 0483c3596cb34dec881b31f57e2c367c76dd026d
    private String status;

    public Incident() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getSeverity() {
        return severity;
    }

    public void setSeverity(String severity) {
        this.severity = severity;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
