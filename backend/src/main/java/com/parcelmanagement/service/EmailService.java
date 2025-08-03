package com.parcelmanagement.service;

import com.parcelmanagement.entity.Parcel;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailService {
    
    private static final Logger logger = LoggerFactory.getLogger(EmailService.class);
    
    @Autowired
    private JavaMailSender mailSender;
    
    public void sendParcelBookingConfirmation(Parcel parcel) {
        try {
            SimpleMailMessage message = new SimpleMailMessage();
            message.setTo(parcel.getSender().getEmail());
            message.setSubject("Parcel Booking Confirmation - " + parcel.getTrackingNumber());
            message.setText(buildBookingConfirmationMessage(parcel));
            
            mailSender.send(message);
            logger.info("Booking confirmation email sent to {}", parcel.getSender().getEmail());
            
            // Also send to receiver
            message.setTo(parcel.getReceiverEmail());
            message.setSubject("Incoming Parcel Notification - " + parcel.getTrackingNumber());
            message.setText(buildReceiverNotificationMessage(parcel));
            
            mailSender.send(message);
            logger.info("Receiver notification email sent to {}", parcel.getReceiverEmail());
            
        } catch (Exception e) {
            logger.error("Failed to send booking confirmation email", e);
        }
    }
    
    public void sendStatusUpdateNotification(Parcel parcel) {
        try {
            SimpleMailMessage message = new SimpleMailMessage();
            message.setTo(parcel.getSender().getEmail());
            message.setSubject("Parcel Status Update - " + parcel.getTrackingNumber());
            message.setText(buildStatusUpdateMessage(parcel));
            
            mailSender.send(message);
            logger.info("Status update email sent to {}", parcel.getSender().getEmail());
            
            // Also send to receiver
            message.setTo(parcel.getReceiverEmail());
            mailSender.send(message);
            logger.info("Status update email sent to {}", parcel.getReceiverEmail());
            
        } catch (Exception e) {
            logger.error("Failed to send status update email", e);
        }
    }
    
    private String buildBookingConfirmationMessage(Parcel parcel) {
        return String.format("""
            Dear %s,
            
            Your parcel booking has been confirmed!
            
            Tracking Number: %s
            Receiver: %s
            Pickup Location: %s
            Delivery Location: %s
            Estimated Delivery: %s
            Cost: $%.2f
            
            You can track your parcel using the tracking number above.
            
            Thank you for choosing our service!
            
            Best regards,
            Parcel Management Team
            """,
            parcel.getSender().getFirstName(),
            parcel.getTrackingNumber(),
            parcel.getReceiverName(),
            parcel.getPickupLocation().toString(),
            parcel.getDeliveryLocation().toString(),
            parcel.getEstimatedDelivery(),
            parcel.getCost()
        );
    }
    
    private String buildReceiverNotificationMessage(Parcel parcel) {
        return String.format("""
            Dear %s,
            
            You have an incoming parcel!
            
            Tracking Number: %s
            From: %s %s
            Estimated Delivery: %s
            
            You can track this parcel using the tracking number above.
            
            Best regards,
            Parcel Management Team
            """,
            parcel.getReceiverName(),
            parcel.getTrackingNumber(),
            parcel.getSender().getFirstName(),
            parcel.getSender().getLastName(),
            parcel.getEstimatedDelivery()
        );
    }
    
    private String buildStatusUpdateMessage(Parcel parcel) {
        return String.format("""
            Dear Customer,
            
            Your parcel status has been updated!
            
            Tracking Number: %s
            Current Status: %s
            
            You can track your parcel for more details using the tracking number above.
            
            Best regards,
            Parcel Management Team
            """,
            parcel.getTrackingNumber(),
            parcel.getStatus()
        );
    }
}