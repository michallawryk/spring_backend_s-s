package com.example.sales.dto;

import lombok.Getter;
import lombok.Setter;

public class JwtResponse {
    @Getter @Setter
    private String token;
    @Getter @Setter
    private String username;
    @Getter @Setter
    private String role;

    public JwtResponse(String token, String username, String role) {
        this.token = token;
        this.username = username;
        this.role = role;
    }
}