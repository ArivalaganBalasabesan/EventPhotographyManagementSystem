package com.shutterwave.service.impl;

import com.shutterwave.model.Booking;
import com.shutterwave.service.EmailService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailServiceImpl implements EmailService {

    private final JavaMailSender mailSender;

    public EmailServiceImpl(JavaMailSender mailSender) {
        this.mailSender = mailSender;
    }

    @Value("${spring.mail.username}")   // sender (your SMTP user)
    private String from;

    @Value("${app.admin.email}")        // admin recipient
    private String adminEmail;

    @Override
    public void sendBookingConfirmation(String to, String subject, String body) {
        SimpleMailMessage msg = new SimpleMailMessage();
        msg.setFrom(from);

        // Send to client + admin together
        msg.setTo(to);                 // client email
        msg.setCc(adminEmail);         // admin gets a copy
        msg.setSubject(subject);
        msg.setText(body);

        mailSender.send(msg);
    }

    @Override
    public void notifyAdminNewBooking(Booking b) {
        // Optional: you can still keep this if you want a **separate admin-only mail**
        String subject = "New Booking Received - " + b.getEventType();
        String body =
                "A new booking was just created.\n\n" +
                        "Client: " + b.getClientName() + "\n" +
                        "Email : " + b.getClientEmail() + "\n" +
                        "Type  : " + b.getEventType() + "\n" +
                        "When  : " + b.getStartDateTime() + " to " + b.getEndDateTime() + "\n" +
                        "Where : " + b.getLocation() + "\n" +
                        "Status: " + b.getStatus() + "\n\n" +
                        "— ShutterWave Creation";

        sendBookingConfirmation(adminEmail, subject, body);
    }
}
