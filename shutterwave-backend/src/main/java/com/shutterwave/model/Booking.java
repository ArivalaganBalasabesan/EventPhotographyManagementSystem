package com.shutterwave.model;

import com.shutterwave.validation.OnCreate;
import com.shutterwave.validation.OnReschedule;
import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

@Entity
@Table(name = "booking") // your table name
public class Booking {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Name is required")
    @Column(name = "client_name")
    private String clientName;

    @NotBlank(message = "Session type is required")
    @Column(name = "event_type")
    private String eventType;

    @NotBlank(message = "Location is required")
    private String location;

    @NotNull(message = "Start date & time is required", groups = {OnCreate.class, OnReschedule.class})
    @Future(message = "Start date must be in the future", groups = {OnCreate.class, OnReschedule.class})
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm")              // keep if your form posts "2025-09-30 12:00"
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm")
    @Column(name = "start_date_time")
    private LocalDateTime startDateTime;

    @NotNull(message = "End date & time is required", groups = {OnCreate.class, OnReschedule.class})
    @Future(message = "End date must be in the future", groups = {OnCreate.class, OnReschedule.class})
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm")
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm")
    @Column(name = "end_date_time")
    private LocalDateTime endDateTime;

    @NotBlank(message = "Email is required")
    @Email(message = "Enter a valid email address")
    @Column(name = "client_email")
    private String clientEmail;

    @Column(name = "status")
    private String status = "Booked";

    // Let DB defaults handle timestamps (so JPA won't try to insert/update them)
    @Column(name = "created_at", insertable = false, updatable = false)
    private LocalDateTime createdAt;

    @Column(name = "updated_at", insertable = false, updatable = false)
    private LocalDateTime updatedAt;

    // getters & setters

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getClientName() { return clientName; }
    public void setClientName(String clientName) { this.clientName = clientName; }

    public String getEventType() { return eventType; }
    public void setEventType(String eventType) { this.eventType = eventType; }

    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }

    public LocalDateTime getStartDateTime() { return startDateTime; }
    public void setStartDateTime(LocalDateTime startDateTime) { this.startDateTime = startDateTime; }

    public LocalDateTime getEndDateTime() { return endDateTime; }
    public void setEndDateTime(LocalDateTime endDateTime) { this.endDateTime = endDateTime; }

    public String getClientEmail() { return clientEmail; }
    public void setClientEmail(String clientEmail) { this.clientEmail = clientEmail; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public LocalDateTime getUpdatedAt() { return updatedAt; }
}
