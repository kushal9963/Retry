package com.parcelmanagement.service;

import com.parcelmanagement.entity.Invoice;
import com.parcelmanagement.entity.Parcel;
import com.parcelmanagement.repository.InvoiceRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Optional;

@Service
@Transactional
public class InvoiceService {
    
    @Autowired
    private InvoiceRepository invoiceRepository;
    
    public Invoice generateInvoice(Parcel parcel) {
        // Check if invoice already exists
        if (invoiceRepository.existsByParcel(parcel)) {
            throw new RuntimeException("Invoice already exists for this parcel");
        }
        
        BigDecimal subtotal = parcel.getCost();
        BigDecimal taxRate = BigDecimal.valueOf(0.08); // 8% tax
        BigDecimal tax = subtotal.multiply(taxRate);
        
        Invoice invoice = new Invoice(parcel, subtotal, tax);
        return invoiceRepository.save(invoice);
    }
    
    public Optional<Invoice> getInvoiceByTrackingNumber(String trackingNumber) {
        return invoiceRepository.findByParcel_TrackingNumber(trackingNumber);
    }
    
    public Optional<Invoice> getInvoiceByNumber(String invoiceNumber) {
        return invoiceRepository.findByInvoiceNumber(invoiceNumber);
    }
    
    public Invoice updatePaymentStatus(String invoiceNumber, Invoice.PaymentStatus status) {
        Invoice invoice = invoiceRepository.findByInvoiceNumber(invoiceNumber)
                .orElseThrow(() -> new RuntimeException("Invoice not found"));
        
        invoice.setPaymentStatus(status);
        if (status == Invoice.PaymentStatus.PAID) {
            invoice.setPaidAt(LocalDateTime.now());
        }
        
        return invoiceRepository.save(invoice);
    }
}