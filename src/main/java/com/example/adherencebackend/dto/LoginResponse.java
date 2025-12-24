package com.example.adherencebackend.dto;



import lombok.Data;

@Data

public class LoginResponse {
    public boolean success;
    public String role;
    public Long id;     // 👈 NOUVEAU

    public LoginResponse(boolean success, String role, Long id) {
        this.success = success;
        this.role = role;
        this.id = id;
    }
}
