package com.parcelmanagement.controller;

import com.parcelmanagement.entity.Parcel;
import com.parcelmanagement.repository.ParcelRepository;
import com.parcelmanagement.repository.UserRepository;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@CrossOrigin(origins = "*", maxAge = 3600)
@RestController
@RequestMapping("/api/admin")
@SecurityRequirement(name = "bearerAuth")
@PreAuthorize("hasRole('ADMIN')")
@Tag(name = "Admin Dashboard", description = "Admin dashboard APIs")
public class AdminController {
    
    @Autowired
    private ParcelRepository parcelRepository;
    
    @Autowired
    private UserRepository userRepository;
    
    @GetMapping("/dashboard/stats")
    @Operation(summary = "Get dashboard statistics", description = "Get overall system statistics for admin dashboard")
    public ResponseEntity<Map<String, Object>> getDashboardStats() {
        Map<String, Object> stats = new HashMap<>();
        
        // Total counts
        stats.put("totalParcels", parcelRepository.count());
        stats.put("totalUsers", userRepository.count());
        
        // Parcel status counts
        Map<String, Long> statusCounts = new HashMap<>();
        for (Parcel.Status status : Parcel.Status.values()) {
            statusCounts.put(status.name(), parcelRepository.countByStatus(status));
        }
        stats.put("parcelsByStatus", statusCounts);
        
        // Recent activity (last 7 days)
        LocalDateTime weekAgo = LocalDateTime.now().minusDays(7);
        stats.put("recentParcels", parcelRepository.findByCreatedAtBetween(weekAgo, LocalDateTime.now()).size());
        
        // Pending deliveries
        stats.put("pendingDeliveries", parcelRepository.countByStatus(Parcel.Status.OUT_FOR_DELIVERY));
        
        // In transit parcels
        stats.put("inTransitParcels", parcelRepository.countByStatus(Parcel.Status.IN_TRANSIT));
        
        return ResponseEntity.ok(stats);
    }
    
    @GetMapping("/dashboard/recent-parcels")
    @Operation(summary = "Get recent parcels", description = "Get recently created parcels for admin dashboard")
    public ResponseEntity<?> getRecentParcels(@RequestParam(defaultValue = "10") int limit) {
        // This would typically use a custom query with limit
        // For simplicity, we'll use the existing methods
        return ResponseEntity.ok("Recent parcels data - implement with custom repository method");
    }
}