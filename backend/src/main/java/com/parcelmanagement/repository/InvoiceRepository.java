package com.parcelmanagement.repository;

import com.parcelmanagement.entity.Invoice;
import com.parcelmanagement.entity.Parcel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface InvoiceRepository extends JpaRepository<Invoice, Long> {
    
    Optional<Invoice> findByInvoiceNumber(String invoiceNumber);
    
    Optional<Invoice> findByParcel(Parcel parcel);
    
    Boolean existsByParcel(Parcel parcel);
    
    @Query("SELECT i FROM Invoice i WHERE i.parcel.trackingNumber = ?1")
    Optional<Invoice> findByParcel_TrackingNumber(String trackingNumber);
}