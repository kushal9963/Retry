package com.parcelmanagement.dto;

import com.parcelmanagement.entity.Parcel;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class ParcelResponse {
    
    private Long id;
    private String trackingNumber;
    private String senderName;
    private String receiverName;
    private String receiverEmail;
    private String receiverPhone;
    private String pickupLocation;
    private String deliveryLocation;
    private Double weight;
    private Double length;
    private Double width;
    private Double height;
    private String description;
    private Parcel.Status status;
    private Parcel.Priority priority;
    private BigDecimal cost;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private LocalDateTime pickupDate;
    private LocalDateTime deliveryDate;
    private LocalDateTime estimatedDelivery;
    
    // Constructors
    public ParcelResponse() {}
    
    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public String getTrackingNumber() { return trackingNumber; }
    public void setTrackingNumber(String trackingNumber) { this.trackingNumber = trackingNumber; }
    
    public String getSenderName() { return senderName; }
    public void setSenderName(String senderName) { this.senderName = senderName; }
    
    public String getReceiverName() { return receiverName; }
    public void setReceiverName(String receiverName) { this.receiverName = receiverName; }
    
    public String getReceiverEmail() { return receiverEmail; }
    public void setReceiverEmail(String receiverEmail) { this.receiverEmail = receiverEmail; }
    
    public String getReceiverPhone() { return receiverPhone; }
    public void setReceiverPhone(String receiverPhone) { this.receiverPhone = receiverPhone; }
    
    public String getPickupLocation() { return pickupLocation; }
    public void setPickupLocation(String pickupLocation) { this.pickupLocation = pickupLocation; }
    
    public String getDeliveryLocation() { return deliveryLocation; }
    public void setDeliveryLocation(String deliveryLocation) { this.deliveryLocation = deliveryLocation; }
    
    public Double getWeight() { return weight; }
    public void setWeight(Double weight) { this.weight = weight; }
    
    public Double getLength() { return length; }
    public void setLength(Double length) { this.length = length; }
    
    public Double getWidth() { return width; }
    public void setWidth(Double width) { this.width = width; }
    
    public Double getHeight() { return height; }
    public void setHeight(Double height) { this.height = height; }
    
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    
    public Parcel.Status getStatus() { return status; }
    public void setStatus(Parcel.Status status) { this.status = status; }
    
    public Parcel.Priority getPriority() { return priority; }
    public void setPriority(Parcel.Priority priority) { this.priority = priority; }
    
    public BigDecimal getCost() { return cost; }
    public void setCost(BigDecimal cost) { this.cost = cost; }
    
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
    
    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }
    
    public LocalDateTime getPickupDate() { return pickupDate; }
    public void setPickupDate(LocalDateTime pickupDate) { this.pickupDate = pickupDate; }
    
    public LocalDateTime getDeliveryDate() { return deliveryDate; }
    public void setDeliveryDate(LocalDateTime deliveryDate) { this.deliveryDate = deliveryDate; }
    
    public LocalDateTime getEstimatedDelivery() { return estimatedDelivery; }
    public void setEstimatedDelivery(LocalDateTime estimatedDelivery) { this.estimatedDelivery = estimatedDelivery; }
}