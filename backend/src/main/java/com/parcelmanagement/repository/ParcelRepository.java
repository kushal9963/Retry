package com.parcelmanagement.repository;

import com.parcelmanagement.entity.Parcel;
import com.parcelmanagement.entity.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface ParcelRepository extends JpaRepository<Parcel, Long> {
    
    Optional<Parcel> findByTrackingNumber(String trackingNumber);
    
    List<Parcel> findBySender(User sender);
    
    List<Parcel> findByReceiver(User receiver);
    
    List<Parcel> findByStatus(Parcel.Status status);
    
    Page<Parcel> findBySender(User sender, Pageable pageable);
    
    Page<Parcel> findByReceiver(User receiver, Pageable pageable);
    
    Page<Parcel> findByStatus(Parcel.Status status, Pageable pageable);
    
    @Query("SELECT p FROM Parcel p WHERE p.sender = ?1 OR p.receiver = ?1")
    List<Parcel> findByUser(User user);
    
    @Query("SELECT p FROM Parcel p WHERE p.sender = ?1 OR p.receiver = ?1")
    Page<Parcel> findByUser(User user, Pageable pageable);
    
    @Query("SELECT COUNT(p) FROM Parcel p WHERE p.status = ?1")
    Long countByStatus(Parcel.Status status);
    
    @Query("SELECT p FROM Parcel p WHERE p.createdAt BETWEEN ?1 AND ?2")
    List<Parcel> findByCreatedAtBetween(LocalDateTime startDate, LocalDateTime endDate);
    
    @Query("SELECT p FROM Parcel p WHERE p.receiverName LIKE %?1% OR p.receiverEmail LIKE %?1% OR p.trackingNumber LIKE %?1%")
    List<Parcel> findBySearchTerm(String searchTerm);
    
    @Query("SELECT p FROM Parcel p WHERE p.receiverName LIKE %?1% OR p.receiverEmail LIKE %?1% OR p.trackingNumber LIKE %?1%")
    Page<Parcel> findBySearchTerm(String searchTerm, Pageable pageable);
}