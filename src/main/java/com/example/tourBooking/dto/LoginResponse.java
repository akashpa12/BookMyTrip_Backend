package com.example.tourBooking.dto;

public class LoginResponse {

    private String token;

    private String role;

    private String email;

    // ================= CONSTRUCTOR =================

    public LoginResponse(
            String token,
            String role,
            String email
    ) {

        this.token = token;

        this.role = role;

        this.email = email;
    }

    // ================= GETTERS =================

    public String getToken() {
        return token;
    }

    public String getRole() {
        return role;
    }

    public String getEmail() {
        return email;
    }

    // ================= SETTERS =================

    public void setToken(String token) {
        this.token = token;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}