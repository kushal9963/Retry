package com.parcelmanagement.controller;

import com.parcelmanagement.dto.TrackingResponse;
import com.parcelmanagement.service.TrackingService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "*", maxAge = 3600)
@RestController
@RequestMapping("/api/tracking")
@Tag(name = "Tracking", description = "Parcel tracking APIs")
public class TrackingController {
    
    @Autowired
    private TrackingService trackingService;
    
    @GetMapping("/public/{trackingNumber}")
    @Operation(summary = "Track parcel (Public)", description = "Get tracking history for a parcel by tracking number - public access")
    public ResponseEntity<List<TrackingResponse>> trackParcelPublic(@PathVariable String trackingNumber) {
        List<TrackingResponse> trackingHistory = trackingService.getTrackingHistory(trackingNumber);
        return ResponseEntity.ok(trackingHistory);
    }
    
    @GetMapping("/{trackingNumber}")
    @SecurityRequirement(name = "bearerAuth")
    @Operation(summary = "Track parcel", description = "Get tracking history for a parcel by tracking number")
    public ResponseEntity<List<TrackingResponse>> trackParcel(@PathVariable String trackingNumber) {
        List<TrackingResponse> trackingHistory = trackingService.getTrackingHistory(trackingNumber);
        return ResponseEntity.ok(trackingHistory);
    }
    
    @GetMapping("/parcel/{parcelId}")
    @SecurityRequirement(name = "bearerAuth")
    @Operation(summary = "Get parcel tracking history", description = "Get tracking history for a parcel by parcel ID")
    public ResponseEntity<List<TrackingResponse>> getParcelTrackingHistory(@PathVariable Long parcelId) {
        List<TrackingResponse> trackingHistory = trackingService.getParcelTrackingHistory(parcelId);
        return ResponseEntity.ok(trackingHistory);
    }
}