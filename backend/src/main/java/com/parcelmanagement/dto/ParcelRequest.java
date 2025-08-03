package com.parcelmanagement.dto;

import com.parcelmanagement.entity.Parcel;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class ParcelRequest {
    
    @NotBlank
    @Size(max = 100)
    private String receiverName;
    
    @NotBlank
    @Email
    @Size(max = 100)
    private String receiverEmail;
    
    @Size(max = 15)
    private String receiverPhone;
    
    // Pickup Location
    @NotBlank
    @Size(max = 200)
    private String pickupAddress;
    
    @NotBlank
    @Size(max = 100)
    private String pickupCity;
    
    @NotBlank
    @Size(max = 100)
    private String pickupState;
    
    @NotBlank
    @Size(max = 20)
    private String pickupZipCode;
    
    @NotBlank
    @Size(max = 100)
    private String pickupCountry;
    
    // Delivery Location
    @NotBlank
    @Size(max = 200)
    private String deliveryAddress;
    
    @NotBlank
    @Size(max = 100)
    private String deliveryCity;
    
    @NotBlank
    @Size(max = 100)
    private String deliveryState;
    
    @NotBlank
    @Size(max = 20)
    private String deliveryZipCode;
    
    @NotBlank
    @Size(max = 100)
    private String deliveryCountry;
    
    // Parcel Details
    @NotNull
    @DecimalMin(value = "0.1")
    private Double weight;
    
    @NotNull
    @DecimalMin(value = "0.1")
    private Double length;
    
    @NotNull
    @DecimalMin(value = "0.1")
    private Double width;
    
    @NotNull
    @DecimalMin(value = "0.1")
    private Double height;
    
    @Size(max = 500)
    private String description;
    
    private Parcel.Priority priority = Parcel.Priority.STANDARD;
    
    // Constructors
    public ParcelRequest() {}
    
    // Getters and Setters
    public String getReceiverName() { return receiverName; }
    public void setReceiverName(String receiverName) { this.receiverName = receiverName; }
    
    public String getReceiverEmail() { return receiverEmail; }
    public void setReceiverEmail(String receiverEmail) { this.receiverEmail = receiverEmail; }
    
    public String getReceiverPhone() { return receiverPhone; }
    public void setReceiverPhone(String receiverPhone) { this.receiverPhone = receiverPhone; }
    
    public String getPickupAddress() { return pickupAddress; }
    public void setPickupAddress(String pickupAddress) { this.pickupAddress = pickupAddress; }
    
    public String getPickupCity() { return pickupCity; }
    public void setPickupCity(String pickupCity) { this.pickupCity = pickupCity; }
    
    public String getPickupState() { return pickupState; }
    public void setPickupState(String pickupState) { this.pickupState = pickupState; }
    
    public String getPickupZipCode() { return pickupZipCode; }
    public void setPickupZipCode(String pickupZipCode) { this.pickupZipCode = pickupZipCode; }
    
    public String getPickupCountry() { return pickupCountry; }
    public void setPickupCountry(String pickupCountry) { this.pickupCountry = pickupCountry; }
    
    public String getDeliveryAddress() { return deliveryAddress; }
    public void setDeliveryAddress(String deliveryAddress) { this.deliveryAddress = deliveryAddress; }
    
    public String getDeliveryCity() { return deliveryCity; }
    public void setDeliveryCity(String deliveryCity) { this.deliveryCity = deliveryCity; }
    
    public String getDeliveryState() { return deliveryState; }
    public void setDeliveryState(String deliveryState) { this.deliveryState = deliveryState; }
    
    public String getDeliveryZipCode() { return deliveryZipCode; }
    public void setDeliveryZipCode(String deliveryZipCode) { this.deliveryZipCode = deliveryZipCode; }
    
    public String getDeliveryCountry() { return deliveryCountry; }
    public void setDeliveryCountry(String deliveryCountry) { this.deliveryCountry = deliveryCountry; }
    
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
    
    public Parcel.Priority getPriority() { return priority; }
    public void setPriority(Parcel.Priority priority) { this.priority = priority; }
}