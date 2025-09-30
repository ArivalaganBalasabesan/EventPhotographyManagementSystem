package com.shutterwave.controller;

import com.shutterwave.model.Client;
import com.shutterwave.repository.ClientRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    @Autowired
    private ClientRepository clientRepository;

    // Simulated user data for photographer, admin, technical-support (hardcoded for now)
    private Map<String, Map<String, String>> users = new HashMap<>();

    public AuthController() {
        users.put("arshad", Map.of("role", "photographer", "password", "bala@05"));
        users.put("kavindya", Map.of("role", "admin", "password", "bala@05"));
        users.put("nimal", Map.of("role", "technical-support", "password", "bala@05"));
    }

//    @PostMapping("/login")
//    public ResponseEntity<Map<String, String>> login(@RequestBody Map<String, String> credentials) {
//        String username = credentials.get("username");
//        String password = credentials.get("password");
//        String role = credentials.get("role");
//
//        // Check predefined users (photographer, admin, technical-support)
//        if (users.containsKey(username)) {
//            Map<String, String> userDetails = users.get(username);
//            if (userDetails.get("password").equals(password)) {
//                Map<String, String> response = new HashMap<>();
//                response.put("message", "Login successful");
//                response.put("role", userDetails.get("role"));
//                return ResponseEntity.ok(response);
//            }
//        }

//        // Check client from database
//        Client client = clientRepository.findByUsername(username);
//        if (client != null && client.getPassword().equals(password) && role.equals("client")) {
//            Map<String, String> response = new HashMap<>();
//            response.put("message", "Login successful");
//            response.put("role", "client");
//            return ResponseEntity.ok(response);
//        }
//
//        return ResponseEntity.status(401).body(Map.of("message", "Invalid credentials"));
//    }

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody Map<String, String> payload) {
        String username = payload.get("username");
        String password = payload.get("password");
        String role = payload.getOrDefault("role", "client");

        if (!"client".equalsIgnoreCase(role)) {
            return ResponseEntity.badRequest().body(Map.of("message", "Only client registrations are allowed"));
        }

        if (username == null || username.isBlank() || password == null || password.length() < 6) {
            return ResponseEntity.badRequest().body(Map.of("message", "Invalid input. Password must be at least 6 characters."));
        }

        if (clientRepository.findByUsername(username) != null) {
            return ResponseEntity.status(409).body(Map.of("message", "Username already exists"));
        }

        Client client = new Client();
        client.setUsername(username);
        client.setPassword(password); // NOTE: For production, hash passwords
        clientRepository.save(client);

        return ResponseEntity.ok(Map.of("message", "Registration successful", "role", "client"));
    }
}