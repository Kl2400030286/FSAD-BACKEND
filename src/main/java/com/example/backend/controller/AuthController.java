package com.example.backend.controller;

import com.example.backend.entity.User;
import com.example.backend.payload.request.LoginRequest;
import com.example.backend.payload.request.SignupRequest;
import com.example.backend.payload.response.JwtResponse;
import com.example.backend.payload.response.MessageResponse;
import com.example.backend.repository.UserRepository;
import com.example.backend.security.JwtUtils;
import com.example.backend.security.UserDetailsImpl;
import com.example.backend.service.EmailService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

@CrossOrigin(origins = "http://localhost:5173", maxAge = 3600)
@RestController
@RequestMapping("/api/auth")
@Tag(name = "Authentication Controller", description = "Endpoints for user registration, login, and verification")
public class AuthController {
    @Autowired
    AuthenticationManager authenticationManager;

    @Autowired
    UserRepository userRepository;

    @Autowired
    PasswordEncoder encoder;

    @Autowired
    JwtUtils jwtUtils;

    @Autowired
    EmailService emailService;

    @PostMapping("/login")
    @Operation(summary = "Authenticate user", description = "Validates user credentials and returns a JWT token")
    public ResponseEntity<?> authenticateUser(@RequestBody LoginRequest loginRequest) {
        System.out.println("Login attempt for: " + loginRequest.getEmail());
        try {
            Authentication authentication = authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(loginRequest.getEmail(), loginRequest.getPassword()));

            SecurityContextHolder.getContext().setAuthentication(authentication);
            String jwt = jwtUtils.generateJwtToken(authentication);

            UserDetailsImpl userDetails = (UserDetailsImpl) authentication.getPrincipal();
            System.out.println("Login successful for: " + loginRequest.getEmail());

            return ResponseEntity.ok(new JwtResponse(jwt,
                    userDetails.getId(),
                    userDetails.getName(),
                    userDetails.getEmail(),
                    userDetails.getRole()));
        } catch (Exception e) {
            System.err.println("Login failed for: " + loginRequest.getEmail() + " - " + e.getMessage());
            throw e;
        }
    }

    @PostMapping("/register")
    @Operation(summary = "Register new user", description = "Creates a new user account and sends a verification email")
    public ResponseEntity<?> registerUser(@RequestBody SignupRequest signUpRequest) {
        if (userRepository.existsByEmail(signUpRequest.getEmail())) {
            return ResponseEntity
                    .badRequest()
                    .body(new MessageResponse("Error: Email is already in use!"));
        }

        // Create new user's account
        User user = new User(signUpRequest.getName(),
                signUpRequest.getEmail(),
                encoder.encode(signUpRequest.getPassword()));

        if (signUpRequest.getRole() != null) {
            try {
                user.setRole(com.example.backend.entity.Role.valueOf(signUpRequest.getRole().toUpperCase()));
            } catch (IllegalArgumentException e) {
                // Default to STUDENT if invalid string
                user.setRole(com.example.backend.entity.Role.STUDENT);
            }
        }

        // Setup user verification state
        user.setVerificationCode(null); // Set to null as requested
        user.setVerified(true); // Auto-verify to allow immediate login

        userRepository.save(user);

        return ResponseEntity.ok(new MessageResponse("User registered successfully. You can now login!"));
    }

    @PostMapping("/verify")
    @Operation(summary = "Verify account", description = "Verifies user email using the 6-digit code sent during registration")
    public ResponseEntity<?> verifyUser(@RequestBody com.example.backend.payload.request.VerifyRequest request) {
        java.util.Optional<User> optionalUser = userRepository.findByEmail(request.getEmail());
        
        if (optionalUser.isEmpty()) {
            return ResponseEntity.badRequest().body(new MessageResponse("Error: User not found."));
        }

        User user = optionalUser.get();
        
        if (user.isVerified()) {
            return ResponseEntity.badRequest().body(new MessageResponse("Error: User is already verified."));
        }
        
        if (user.getVerificationCode() != null && user.getVerificationCode().equals(request.getCode())) {
            user.setVerified(true);
            user.setVerificationCode(null);
            userRepository.save(user);
            return ResponseEntity.ok(new MessageResponse("Account verified successfully!"));
        }

        return ResponseEntity.badRequest().body(new MessageResponse("Error: Verification code is incorrect."));
    }

    @GetMapping("/me")
    @Operation(summary = "Get current user profile", description = "Returns profile information for the currently authenticated user")
    public ResponseEntity<?> getCurrentUser() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication == null || !authentication.isAuthenticated() || authentication instanceof org.springframework.security.authentication.AnonymousAuthenticationToken) {
            return ResponseEntity.status(401).body(new MessageResponse("Error: Unauthorized"));
        }
        
        UserDetailsImpl userDetails = (UserDetailsImpl) authentication.getPrincipal();
        return ResponseEntity.ok(new JwtResponse(null, 
                userDetails.getId(), 
                userDetails.getName(), 
                userDetails.getEmail(),
                userDetails.getRole()));
    }
}
