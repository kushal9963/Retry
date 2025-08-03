package com.parcelmanagement.repository;

import com.parcelmanagement.entity.Parcel;
import com.parcelmanagement.entity.Tracking;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TrackingRepository extends JpaRepository<Tracking, Long> {
    
    List<Tracking> findByParcel(Parcel parcel);
    
    @Query("SELECT t FROM Tracking t WHERE t.parcel = ?1 ORDER BY t.timestamp DESC")
    List<Tracking> findByParcelOrderByTimestampDesc(Parcel parcel);
    
    @Query("SELECT t FROM Tracking t WHERE t.parcel.trackingNumber = ?1 ORDER BY t.timestamp DESC")
    List<Tracking> findByTrackingNumberOrderByTimestampDesc(String trackingNumber);
}