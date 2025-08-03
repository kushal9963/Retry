package com.parcelmanagement.service;

import com.parcelmanagement.dto.TrackingResponse;
import com.parcelmanagement.entity.Parcel;
import com.parcelmanagement.entity.Tracking;
import com.parcelmanagement.entity.User;
import com.parcelmanagement.repository.ParcelRepository;
import com.parcelmanagement.repository.TrackingRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class TrackingService {
    
    @Autowired
    private TrackingRepository trackingRepository;
    
    @Autowired
    private ParcelRepository parcelRepository;
    
    public List<TrackingResponse> getTrackingHistory(String trackingNumber) {
        return trackingRepository.findByTrackingNumberOrderByTimestampDesc(trackingNumber)
                .stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());
    }
    
    public Tracking addTrackingEntry(Parcel parcel, Parcel.Status status, 
                                   String description, String location, User updatedBy) {
        Tracking tracking = new Tracking(parcel, status, description, location, updatedBy);
        return trackingRepository.save(tracking);
    }
    
    public List<TrackingResponse> getParcelTrackingHistory(Long parcelId) {
        Parcel parcel = parcelRepository.findById(parcelId)
                .orElseThrow(() -> new RuntimeException("Parcel not found"));
        
        return trackingRepository.findByParcelOrderByTimestampDesc(parcel)
                .stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());
    }
    
    private TrackingResponse convertToResponse(Tracking tracking) {
        String updatedByName = tracking.getUpdatedBy() != null ? 
                tracking.getUpdatedBy().getFirstName() + " " + tracking.getUpdatedBy().getLastName() : 
                "System";
        
        return new TrackingResponse(
                tracking.getId(),
                tracking.getStatus(),
                tracking.getDescription(),
                tracking.getLocation(),
                tracking.getTimestamp(),
                updatedByName
        );
    }
}