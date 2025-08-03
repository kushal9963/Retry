package com.parcelmanagement.controller;

import com.parcelmanagement.dto.ParcelRequest;
import com.parcelmanagement.dto.ParcelResponse;
import com.parcelmanagement.entity.Parcel;
import com.parcelmanagement.service.ParcelService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "*", maxAge = 3600)
@RestController
@RequestMapping("/api/parcels")
@SecurityRequirement(name = "bearerAuth")
@Tag(name = "Parcel Management", description = "Parcel management APIs")
public class ParcelController {
    
    @Autowired
    private ParcelService parcelService;
    
    @PostMapping
    @Operation(summary = "Create new parcel", description = "Book a new parcel for delivery")
    public ResponseEntity<ParcelResponse> createParcel(@Valid @RequestBody ParcelRequest request) {
        ParcelResponse response = parcelService.createParcel(request);
        return ResponseEntity.ok(response);
    }
    
    @GetMapping("/my-parcels")
    @Operation(summary = "Get user's parcels", description = "Get all parcels for the authenticated user")
    public ResponseEntity<List<ParcelResponse>> getUserParcels() {
        List<ParcelResponse> parcels = parcelService.getUserParcels();
        return ResponseEntity.ok(parcels);
    }
    
    @GetMapping("/my-parcels/paginated")
    @Operation(summary = "Get user's parcels (paginated)", description = "Get paginated parcels for the authenticated user")
    public ResponseEntity<Page<ParcelResponse>> getUserParcelsPaginated(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "createdAt") String sortBy,
            @RequestParam(defaultValue = "desc") String sortDir) {
        
        Sort sort = sortDir.equalsIgnoreCase("desc") ? 
                Sort.by(sortBy).descending() : Sort.by(sortBy).ascending();
        Pageable pageable = PageRequest.of(page, size, sort);
        
        Page<ParcelResponse> parcels = parcelService.getUserParcels(pageable);
        return ResponseEntity.ok(parcels);
    }
    
    @GetMapping("/{trackingNumber}")
    @Operation(summary = "Get parcel by tracking number", description = "Get parcel details by tracking number")
    public ResponseEntity<ParcelResponse> getParcelByTrackingNumber(@PathVariable String trackingNumber) {
        return parcelService.getParcelByTrackingNumber(trackingNumber)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
    
    @GetMapping("/admin/all")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Get all parcels (Admin)", description = "Get all parcels in the system (Admin only)")
    public ResponseEntity<Page<ParcelResponse>> getAllParcels(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "createdAt") String sortBy,
            @RequestParam(defaultValue = "desc") String sortDir) {
        
        Sort sort = sortDir.equalsIgnoreCase("desc") ? 
                Sort.by(sortBy).descending() : Sort.by(sortBy).ascending();
        Pageable pageable = PageRequest.of(page, size, sort);
        
        Page<ParcelResponse> parcels = parcelService.getAllParcels(pageable);
        return ResponseEntity.ok(parcels);
    }
    
    @GetMapping("/admin/status/{status}")
    @PreAuthorize("hasAnyRole('ADMIN', 'STAFF')")
    @Operation(summary = "Get parcels by status", description = "Get parcels filtered by status (Admin/Staff only)")
    public ResponseEntity<Page<ParcelResponse>> getParcelsByStatus(
            @PathVariable Parcel.Status status,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "createdAt") String sortBy,
            @RequestParam(defaultValue = "desc") String sortDir) {
        
        Sort sort = sortDir.equalsIgnoreCase("desc") ? 
                Sort.by(sortBy).descending() : Sort.by(sortBy).ascending();
        Pageable pageable = PageRequest.of(page, size, sort);
        
        Page<ParcelResponse> parcels = parcelService.getParcelsByStatus(status, pageable);
        return ResponseEntity.ok(parcels);
    }
    
    @GetMapping("/admin/search")
    @PreAuthorize("hasAnyRole('ADMIN', 'STAFF')")
    @Operation(summary = "Search parcels", description = "Search parcels by various criteria (Admin/Staff only)")
    public ResponseEntity<Page<ParcelResponse>> searchParcels(
            @RequestParam String searchTerm,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "createdAt") String sortBy,
            @RequestParam(defaultValue = "desc") String sortDir) {
        
        Sort sort = sortDir.equalsIgnoreCase("desc") ? 
                Sort.by(sortBy).descending() : Sort.by(sortBy).ascending();
        Pageable pageable = PageRequest.of(page, size, sort);
        
        Page<ParcelResponse> parcels = parcelService.searchParcels(searchTerm, pageable);
        return ResponseEntity.ok(parcels);
    }
    
    @PutMapping("/staff/{trackingNumber}/status")
    @PreAuthorize("hasAnyRole('ADMIN', 'STAFF')")
    @Operation(summary = "Update parcel status", description = "Update parcel status and add tracking entry (Admin/Staff only)")
    public ResponseEntity<ParcelResponse> updateParcelStatus(
            @PathVariable String trackingNumber,
            @RequestParam Parcel.Status status,
            @RequestParam String description,
            @RequestParam(required = false) String location) {
        
        ParcelResponse response = parcelService.updateParcelStatus(trackingNumber, status, description, location);
        return ResponseEntity.ok(response);
    }
}