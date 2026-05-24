package com.gnvi.service.auth.service.impl;

import com.gnvi.service.auth.model.AuthRequest;
import com.gnvi.service.auth.model.AuthResponse;
import com.gnvi.service.auth.model.User;
import com.gnvi.service.auth.model.UserRegistrationRequest;
import com.gnvi.service.auth.repository.UserRepository;
import com.gnvi.service.auth.service.CustomUserDetailsService;
import com.gnvi.service.auth.service.UserService;
import com.gnvi.service.auth.util.JwtUtil;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements UserService {

//    AuthResponse authenticate(AuthRequest request);
//    ResponseEntity<?> register(UserRegistrationRequest request);

    private final AuthenticationManager authManager;
    private final JwtUtil jwtUtil;
    private final CustomUserDetailsService userDetailsService;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserServiceImpl(AuthenticationManager authManager,
                       JwtUtil jwtUtil,
                       CustomUserDetailsService userDetailsService,
                       UserRepository userRepository,
                       PasswordEncoder passwordEncoder) {
        this.authManager = authManager;
        this.jwtUtil = jwtUtil;
        this.userDetailsService = userDetailsService;
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public AuthResponse authenticate(AuthRequest request) {
        authManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.getUsername(), request.getPassword())
        );

        UserDetails userDetails = userDetailsService.loadUserByUsername(request.getUsername());
        String token = jwtUtil.generateToken(userDetails);
        return new AuthResponse(token);
    }

    public ResponseEntity<?> register(UserRegistrationRequest request) {
        if (userRepository.findByUsername(request.getUsername()).isPresent()) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body("Username is already taken");
        }

        String encodedPassword = passwordEncoder.encode(request.getPassword());
        User newUser = User.builder()
                .username(request.getUsername())
                .password(encodedPassword)
                .mailId(request.getMailId())
                .mobileNumber(request.getMobileNumber())
                .companyName(request.getCompanyName())
                .companyId(request.getCompanyId())
                .role(request.getRole())
                .status(request.getStatus())
                .build();
        userRepository.save(newUser);
        return ResponseEntity.status(HttpStatus.CREATED).body("User registered successfully");
    }
}
