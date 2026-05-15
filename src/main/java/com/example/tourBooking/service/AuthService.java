package com.example.tourBooking.service;

import com.example.tourBooking.entity.*;
import com.example.tourBooking.dto.LoginResponse;
import com.example.tourBooking.repository.UserRepository;
import com.example.tourBooking.security.JwtService;
import org.springframework.security.authentication.*;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private final UserRepository repository;
    private final PasswordEncoder encoder;
    private final AuthenticationManager authManager;
    private final JwtService jwtService;

    public AuthService(UserRepository repository,
                       PasswordEncoder encoder,
                       AuthenticationManager authManager,
                       JwtService jwtService) {
        this.repository = repository;
        this.encoder = encoder;
        this.authManager = authManager;
        this.jwtService = jwtService;
    }

    public String register(User user) {
        user.setPassword(encoder.encode(user.getPassword()));
        if (user.getRole() == null) user.setRole(Role.USER);

        repository.save(user);
        return "User Registered Successfully";
    }

//    public String login(User user) {
//
//        authManager.authenticate(
//                new UsernamePasswordAuthenticationToken(
//                        user.getEmail(),
//                        user.getPassword()
//                )
//        );
//
//        return jwtService.generateToken(user.getEmail());
//    }
    
    
    
    public LoginResponse login(User user) {

        authManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        user.getEmail(),
                        user.getPassword()
                )
        );

        // FIND USER
        User dbUser = repository
                .findByEmail(user.getEmail())
                .orElseThrow(() ->
                        new RuntimeException("User not found"));

        // GENERATE TOKEN
        String token =
                jwtService.generateToken(user.getEmail());

        // RETURN TOKEN + ROLE + EMAIL
        return new LoginResponse(

                token,

                dbUser.getRole().name(),

                dbUser.getEmail()

        );
    }
}