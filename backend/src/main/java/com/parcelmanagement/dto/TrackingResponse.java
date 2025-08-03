package com.parcelmanagement.dto;

import com.parcelmanagement.entity.Parcel;

import java.time.LocalDateTime;

public class TrackingResponse {
    
    private Long id;
    private Parcel.Status status;
    private String description;
    private String location;
    private LocalDateTime timestamp;
    private String updatedBy;
    
    // Constructors
    public TrackingResponse() {}
    
    public TrackingResponse(Long id, Parcel.Status status, String description, 
                           String location, LocalDateTime timestamp, String updatedBy) {
        this.id = id;
        this.status = status;
        this.description = description;
        this.location = location;
        this.timestamp = timestamp;
        this.updatedBy = updatedBy;
    }
    
    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public Parcel.Status getStatus() { return status; }
    public void setStatus(Parcel.Status status) { this.status = status; }
    
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    
    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }
    
    public LocalDateTime getTimestamp() { return timestamp; }
    public void setTimestamp(LocalDateTime timestamp) { this.timestamp = timestamp; }
    
    public String getUpdatedBy() { return updatedBy; }
    public void setUpdatedBy(String updatedBy) { this.updatedBy = updatedBy; }
}