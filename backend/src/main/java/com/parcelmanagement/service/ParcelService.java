package com.parcelmanagement.service;

import com.parcelmanagement.dto.ParcelRequest;
import com.parcelmanagement.dto.ParcelResponse;
import com.parcelmanagement.entity.*;
import com.parcelmanagement.repository.ParcelRepository;
import com.parcelmanagement.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@Transactional
public class ParcelService {
    
    @Autowired
    private ParcelRepository parcelRepository;
    
    @Autowired
    private UserRepository userRepository;
    
    @Autowired
    private TrackingService trackingService;
    
    @Autowired
    private InvoiceService invoiceService;
    
    @Autowired
    private EmailService emailService;
    
    public ParcelResponse createParcel(ParcelRequest request) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        User sender = userRepository.findByUsername(auth.getName())
                .orElseThrow(() -> new RuntimeException("User not found"));
        
        // Create pickup location
        Location pickupLocation = new Location(
                request.getPickupAddress(),
                request.getPickupCity(),
                request.getPickupState(),
                request.getPickupZipCode(),
                request.getPickupCountry()
        );
        
        // Create delivery location
        Location deliveryLocation = new Location(
                request.getDeliveryAddress(),
                request.getDeliveryCity(),
                request.getDeliveryState(),
                request.getDeliveryZipCode(),
                request.getDeliveryCountry()
        );
        
        // Create parcel
        Parcel parcel = new Parcel();
        parcel.setSender(sender);
        parcel.setReceiverName(request.getReceiverName());
        parcel.setReceiverEmail(request.getReceiverEmail());
        parcel.setReceiverPhone(request.getReceiverPhone());
        parcel.setPickupLocation(pickupLocation);
        parcel.setDeliveryLocation(deliveryLocation);
        parcel.setWeight(request.getWeight());
        parcel.setLength(request.getLength());
        parcel.setWidth(request.getWidth());
        parcel.setHeight(request.getHeight());
        parcel.setDescription(request.getDescription());
        parcel.setPriority(request.getPriority());
        
        // Calculate cost
        BigDecimal cost = calculateShippingCost(parcel);
        parcel.setCost(cost);
        
        // Set estimated delivery
        parcel.setEstimatedDelivery(calculateEstimatedDelivery(parcel.getPriority()));
        
        // Save parcel
        parcel = parcelRepository.save(parcel);
        
        // Create initial tracking entry
        trackingService.addTrackingEntry(parcel, Parcel.Status.PENDING, 
                "Parcel booking confirmed", "Origin", sender);
        
        // Generate invoice
        invoiceService.generateInvoice(parcel);
        
        // Send confirmation email
        emailService.sendParcelBookingConfirmation(parcel);
        
        return convertToResponse(parcel);
    }
    
    public Optional<ParcelResponse> getParcelByTrackingNumber(String trackingNumber) {
        return parcelRepository.findByTrackingNumber(trackingNumber)
                .map(this::convertToResponse);
    }
    
    public List<ParcelResponse> getUserParcels() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        User user = userRepository.findByUsername(auth.getName())
                .orElseThrow(() -> new RuntimeException("User not found"));
        
        return parcelRepository.findByUser(user).stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());
    }
    
    public Page<ParcelResponse> getUserParcels(Pageable pageable) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        User user = userRepository.findByUsername(auth.getName())
                .orElseThrow(() -> new RuntimeException("User not found"));
        
        return parcelRepository.findByUser(user, pageable)
                .map(this::convertToResponse);
    }
    
    public Page<ParcelResponse> getAllParcels(Pageable pageable) {
        return parcelRepository.findAll(pageable)
                .map(this::convertToResponse);
    }
    
    public Page<ParcelResponse> getParcelsByStatus(Parcel.Status status, Pageable pageable) {
        return parcelRepository.findByStatus(status, pageable)
                .map(this::convertToResponse);
    }
    
    public Page<ParcelResponse> searchParcels(String searchTerm, Pageable pageable) {
        return parcelRepository.findBySearchTerm(searchTerm, pageable)
                .map(this::convertToResponse);
    }
    
    public ParcelResponse updateParcelStatus(String trackingNumber, Parcel.Status status, 
                                           String description, String location) {
        Parcel parcel = parcelRepository.findByTrackingNumber(trackingNumber)
                .orElseThrow(() -> new RuntimeException("Parcel not found"));
        
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        User updatedBy = userRepository.findByUsername(auth.getName())
                .orElseThrow(() -> new RuntimeException("User not found"));
        
        parcel.setStatus(status);
        
        // Update specific dates based on status
        switch (status) {
            case PICKED_UP:
                parcel.setPickupDate(LocalDateTime.now());
                break;
            case DELIVERED:
                parcel.setDeliveryDate(LocalDateTime.now());
                break;
        }
        
        parcel = parcelRepository.save(parcel);
        
        // Add tracking entry
        trackingService.addTrackingEntry(parcel, status, description, location, updatedBy);
        
        // Send status update email
        emailService.sendStatusUpdateNotification(parcel);
        
        return convertToResponse(parcel);
    }
    
    private BigDecimal calculateShippingCost(Parcel parcel) {
        double baseRate = 5.0;
        double weightRate = parcel.getWeight() * 2.0;
        double volumeRate = (parcel.getLength() * parcel.getWidth() * parcel.getHeight()) * 0.1;
        
        double priorityMultiplier = switch (parcel.getPriority()) {
            case EXPRESS -> 1.5;
            case OVERNIGHT -> 2.0;
            default -> 1.0;
        };
        
        double totalCost = (baseRate + weightRate + volumeRate) * priorityMultiplier;
        return BigDecimal.valueOf(Math.round(totalCost * 100.0) / 100.0);
    }
    
    private LocalDateTime calculateEstimatedDelivery(Parcel.Priority priority) {
        LocalDateTime now = LocalDateTime.now();
        return switch (priority) {
            case OVERNIGHT -> now.plusDays(1);
            case EXPRESS -> now.plusDays(2);
            default -> now.plusDays(5);
        };
    }
    
    private ParcelResponse convertToResponse(Parcel parcel) {
        ParcelResponse response = new ParcelResponse();
        response.setId(parcel.getId());
        response.setTrackingNumber(parcel.getTrackingNumber());
        response.setSenderName(parcel.getSender().getFirstName() + " " + parcel.getSender().getLastName());
        response.setReceiverName(parcel.getReceiverName());
        response.setReceiverEmail(parcel.getReceiverEmail());
        response.setReceiverPhone(parcel.getReceiverPhone());
        response.setPickupLocation(parcel.getPickupLocation().toString());
        response.setDeliveryLocation(parcel.getDeliveryLocation().toString());
        response.setWeight(parcel.getWeight());
        response.setLength(parcel.getLength());
        response.setWidth(parcel.getWidth());
        response.setHeight(parcel.getHeight());
        response.setDescription(parcel.getDescription());
        response.setStatus(parcel.getStatus());
        response.setPriority(parcel.getPriority());
        response.setCost(parcel.getCost());
        response.setCreatedAt(parcel.getCreatedAt());
        response.setUpdatedAt(parcel.getUpdatedAt());
        response.setPickupDate(parcel.getPickupDate());
        response.setDeliveryDate(parcel.getDeliveryDate());
        response.setEstimatedDelivery(parcel.getEstimatedDelivery());
        
        return response;
    }
}