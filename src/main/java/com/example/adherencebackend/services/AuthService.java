package com.example.adherencebackend.services;

import com.example.adherencebackend.entities.AppUser;
import com.example.adherencebackend.entities.Role;
import com.example.adherencebackend.repositories.AppUserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final AppUserRepository repo;
    private final PasswordEncoder passwordEncoder;

    public AppUser register(String username, String password, Role role) {
        AppUser u = new AppUser();
        u.setUsername(username);
        u.setPassword(passwordEncoder.encode(password));
        u.setRole(role);
        return repo.save(u);
    }

    public AppUser login(String username, String password) {
        AppUser u = repo.findByUsername(username);

        if (u == null)
            return null;

        if (passwordEncoder.matches(password, u.getPassword()))
            return u;

        return null;
    }
}
