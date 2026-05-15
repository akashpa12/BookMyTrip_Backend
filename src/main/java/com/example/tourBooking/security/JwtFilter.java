package com.example.tourBooking.security;

import java.io.IOException;

import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import com.example.tourBooking.service.CustomUserDetailesService;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class JwtFilter extends OncePerRequestFilter {

    private final JwtService jwtService;
    private final CustomUserDetailesService userDetailsService;

    // CONSTRUCTOR
    public JwtFilter(
            JwtService jwtService,
            CustomUserDetailesService userDetailsService
    ) {

        this.jwtService = jwtService;
        this.userDetailsService = userDetailsService;
    }

    @Override
    protected void doFilterInternal(

            HttpServletRequest request,
            HttpServletResponse response,
            FilterChain filterChain

    ) throws ServletException, IOException {

        // CURRENT API PATH
        String path = request.getServletPath();

        // PUBLIC ROUTES
        if (

                path.startsWith("/api/auth") ||
                path.equals("/api/user/packages") ||
                path.startsWith("/uploads")

        ) {

            filterChain.doFilter(request, response);

            return;
        }

        // GET AUTH HEADER
        String authHeader =
                request.getHeader("Authorization");

        String token = null;
        String email = null;

        // CHECK TOKEN
        if (

                authHeader != null &&
                authHeader.startsWith("Bearer ")

        ) {

            token = authHeader.substring(7);

            try {

                email =
                        jwtService.extractUsername(token);

            } catch (Exception e) {

                System.out.println("Invalid Token");

            }
        }

        // AUTHENTICATE USER
        if (

                email != null &&
                SecurityContextHolder
                        .getContext()
                        .getAuthentication() == null

        ) {

            UserDetails userDetails =

                    userDetailsService
                            .loadUserByUsername(email);

            UsernamePasswordAuthenticationToken authToken =

                    new UsernamePasswordAuthenticationToken(

                            userDetails,
                            null,
                            userDetails.getAuthorities()

                    );

            authToken.setDetails(

                    new WebAuthenticationDetailsSource()
                            .buildDetails(request)

            );

            SecurityContextHolder
                    .getContext()
                    .setAuthentication(authToken);
        }

        filterChain.doFilter(request, response);
    }
}