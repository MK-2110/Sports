package com.example.fetch.controller;

import com.example.fetch.dto.*;
import com.example.fetch.entity.User;
import com.example.fetch.repository.UserRepository;
import com.example.fetch.security.JwtUtil;

import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final UserRepository userRepository;
    private final BCryptPasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    public AuthController(UserRepository userRepository, BCryptPasswordEncoder passwordEncoder, JwtUtil jwtUtil) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtUtil = jwtUtil;
    }

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody RegisterRequest req) {
    	if (userRepository.existsByEmail(req.getEmail())) {
    	    return ResponseEntity.badRequest().body("Email already used");
    	}
    	String role = (req.getRole() == null || req.getRole().isBlank()) ? "ROLE_USER" : req.getRole();
    	User u = new User(req.getName(), req.getEmail(), passwordEncoder.encode(req.getPassword()), req.getPhone(), role);

        userRepository.save(u);
        return ResponseEntity.ok("Registered");
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest req) {
    	var opt = userRepository.findByEmail(req.getEmail());
    	if (opt.isEmpty()) return ResponseEntity.status(401).body("Invalid credentials");
    	var u = opt.get();
    	if (!passwordEncoder.matches(req.getPassword(), u.getPassword())) {
    	    return ResponseEntity.status(401).body("Invalid credentials");
    	}

        String token = jwtUtil.generateToken(u.getEmail(), u.getRole(), u.getId());
        return ResponseEntity.ok(new AuthResponse(token, u.getRole(), u.getId(), u.getEmail()));
    }
}
