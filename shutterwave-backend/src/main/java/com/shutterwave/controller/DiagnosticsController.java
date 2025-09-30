package com.shutterwave.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.sql.DataSource;
import java.sql.Connection;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/diagnostics")
public class DiagnosticsController {

    private final DataSource dataSource;

    public DiagnosticsController(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    @GetMapping("/health")
    public ResponseEntity<Map<String, Object>> checkHealth() {
        Map<String, Object> body = new HashMap<>();
        body.put("application", "UP");

        try (Connection ignored = dataSource.getConnection()) {
            body.put("database", "UP");
        } catch (Exception e) {
            body.put("database", "DOWN");
            body.put("error", e.getMessage());
        }
        return ResponseEntity.ok(body);
    }

    @GetMapping("/logs")
    public ResponseEntity<Map<String, String>> getLogs() {
        Map<String, String> logs = new HashMap<>();
        logs.put("recent", "Simulated log: Application started at " + new Date());
        return ResponseEntity.ok(logs);
    }

    // Convenience alias; directs clients to the proper endpoint
    @GetMapping("/availability")
    public ResponseEntity<Map<String, Object>> availability() {
        Map<String, Object> body = new HashMap<>();
        body.put("message", "Use /api/bookings/availability");
        return ResponseEntity.ok(body);
    }
}
