package com.example.vehiclerental.service;


import com.example.vehiclerental.model.User;
import com.example.vehiclerental.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;

import java.util.Optional;

@Service
public class UserService {

    private final UserRepository userRepo;

    public UserService(UserRepository userRepo) {
        this.userRepo = userRepo;
    }

    /**
     * Register a new user.
     * In production: check duplicates, hash password before saving.
     */
    public User register(User user) {
        if (userRepo.findByEmail(user.getEmail()).isPresent()) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Email already registered");
        }
        if (user.getUsername() != null && !user.getUsername().isBlank() && userRepo.findByUsername(user.getUsername()).isPresent()) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Username already taken");
        }
        if (user.getRole() == null || user.getRole().isBlank()) {
            user.setRole("CUSTOMER");
        }
        return userRepo.save(user);
    }

    /**
     * Find a user by email.
     */
    public Optional<User> findByEmail(String email) {
        return userRepo.findByEmail(email);
    }

    public Optional<User> findById(Long id) {
        return userRepo.findById(id);
    }

    public User save(User user) {
        return userRepo.save(user);
    }

    /**
     * Validate login credentials.
     */
    public Optional<User> loginByEmail(String email, String password) {
        return userRepo.findByEmail(email)
                .filter(u -> u.getPassword().equals(password));
    }

    public Optional<User> loginByUsername(String username, String password) {
        return userRepo.findByUsername(username)
                .filter(u -> u.getPassword().equals(password));
    }

    /**
     * Role-based redirect URL after login.
     */
    public String getRedirectUrl(User user) {
        if (user.getRole().equalsIgnoreCase("ADMIN")) {
            return "/admin/vehicles";
        } else {
            return "/vehicles";
        }
    }
}

