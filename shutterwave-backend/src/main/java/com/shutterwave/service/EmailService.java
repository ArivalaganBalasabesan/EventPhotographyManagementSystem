package com.shutterwave.service;

import com.shutterwave.model.Booking;

public interface EmailService {
    void sendBookingConfirmation(String to, String subject, String body);
    // NEW: notify admin on every booking
    void notifyAdminNewBooking(Booking booking);
}

