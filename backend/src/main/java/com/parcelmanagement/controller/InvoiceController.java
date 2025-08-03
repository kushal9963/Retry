package com.parcelmanagement.controller;

import com.parcelmanagement.entity.Invoice;
import com.parcelmanagement.service.InvoiceService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@CrossOrigin(origins = "*", maxAge = 3600)
@RestController
@RequestMapping("/api/invoices")
@SecurityRequirement(name = "bearerAuth")
@Tag(name = "Invoice Management", description = "Invoice management APIs")
public class InvoiceController {
    
    @Autowired
    private InvoiceService invoiceService;
    
    @GetMapping("/tracking/{trackingNumber}")
    @Operation(summary = "Get invoice by tracking number", description = "Get invoice details by parcel tracking number")
    public ResponseEntity<Invoice> getInvoiceByTrackingNumber(@PathVariable String trackingNumber) {
        return invoiceService.getInvoiceByTrackingNumber(trackingNumber)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
    
    @GetMapping("/{invoiceNumber}")
    @Operation(summary = "Get invoice by number", description = "Get invoice details by invoice number")
    public ResponseEntity<Invoice> getInvoiceByNumber(@PathVariable String invoiceNumber) {
        return invoiceService.getInvoiceByNumber(invoiceNumber)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
    
    @PutMapping("/{invoiceNumber}/payment-status")
    @PreAuthorize("hasAnyRole('ADMIN', 'STAFF')")
    @Operation(summary = "Update payment status", description = "Update invoice payment status (Admin/Staff only)")
    public ResponseEntity<Invoice> updatePaymentStatus(
            @PathVariable String invoiceNumber,
            @RequestParam Invoice.PaymentStatus status) {
        
        Invoice invoice = invoiceService.updatePaymentStatus(invoiceNumber, status);
        return ResponseEntity.ok(invoice);
    }
}