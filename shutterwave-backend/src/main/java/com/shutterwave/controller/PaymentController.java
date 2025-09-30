package com.shutterwave.controller;

import com.stripe.Stripe;
import com.stripe.exception.StripeException;
import com.stripe.model.Charge;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/payments")
public class PaymentController {
    @Value("${stripe.api.key}")
    private String stripeApiKey;

    @PostMapping("/charge")
    public ResponseEntity<Map<String, String>> charge(@RequestBody Map<String, Object> paymentDetails) {
        if (stripeApiKey == null || stripeApiKey.isEmpty()) {
            return ResponseEntity.status(500).body(Map.of("error", "Stripe API key not configured"));
        }

        Stripe.apiKey = stripeApiKey;
        Map<String, Object> params = new HashMap<>();
        params.put("amount", paymentDetails.get("amount")); // Amount in cents
        params.put("currency", "usd");
        params.put("source", paymentDetails.get("token"));
        params.put("description", "Payment for Invoice #" + (paymentDetails.get("invoiceId") != null ? paymentDetails.get("invoiceId") : "N/A"));

        try {
            Charge charge = Charge.create(params);
            Map<String, String> response = new HashMap<>();
            response.put("message", "Payment successful");
            response.put("chargeId", charge.getId());
            return ResponseEntity.ok(response);
        } catch (StripeException e) {
            return ResponseEntity.status(500).body(Map.of("error", e.getMessage()));
        }
    }

    // PRD: alias to root /api/payments (no /charge suffix)
    @PostMapping
    public ResponseEntity<Map<String, String>> createPayment(@RequestBody Map<String, Object> paymentDetails) {
        return charge(paymentDetails);
    }
}