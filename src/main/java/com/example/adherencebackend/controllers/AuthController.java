package com.example.adherencebackend.controllers;

import com.example.adherencebackend.entities.AppUser;
import com.example.adherencebackend.entities.Role;
import com.example.adherencebackend.services.AuthService;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class AuthController {

    private final AuthService authService;

    @PostMapping("/register")
    public AppUser register(@RequestBody RegisterRequest req) {
        return authService.register(req.username, req.password, req.role);
    }

    @PostMapping("/login")
    public LoginResponse login(@RequestBody LoginRequest req) {
        AppUser u = authService.login(req.username, req.password);

        if (u == null)
            return new LoginResponse(false, null, null);

        return new LoginResponse(
                true,
                u.getRole().name(),
                u.getId()     // ENVOYER L’ID AU FRONTEND
        );
    }

    @Data
    static class RegisterRequest {
        public String username;
        public String password;
        public Role role;
    }

    @Data
    static class LoginRequest {
        public String username;
        public String password;
    }

    @Data
    static class LoginResponse {
        public boolean success;
        public String role;
        public Long id;     // 👈 IMPORTANT : ajouter id

        public LoginResponse(boolean success, String role, Long id) {
            this.success = success;
            this.role = role;
            this.id = id;
        }
    }
}
