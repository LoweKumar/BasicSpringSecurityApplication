package com.example.videorental.controller;

import com.example.videorental.model.Role;
import com.example.videorental.model.User;
import com.example.videorental.repository.UserRepository;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.*;
import java.security.Principal;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private BCryptPasswordEncoder passwordEncoder;

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody RegisterRequest req) {
        if (userRepository.findByEmail(req.getEmail()).isPresent()) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body("Email already registered");
        }

        User u = new User();
        u.setEmail(req.getEmail());
        u.setPassword(passwordEncoder.encode(req.getPassword()));
        u.setFirstName(req.getFirstName());
        u.setLastName(req.getLastName());
        if (req.getRole() == null) {
            u.setRole(Role.ROLE_CUSTOMER);
        } else {
            u.setRole(req.getRole());
        }
        userRepository.save(u);
        return ResponseEntity.status(HttpStatus.CREATED).body("User registered successfully");
    }

    // simple endpoint to validate Basic Auth credentials and see current user
    @GetMapping("/login")
    public ResponseEntity<?> login(Principal principal) {
        if (principal == null) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Not authenticated");
        }
        return ResponseEntity.ok(principal.getName());
    }

    @Data
    static class RegisterRequest {
        private String email;
        private String password;
        private String firstName;
        private String lastName;
        private Role role;
    }
}
