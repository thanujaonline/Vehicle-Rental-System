package com.example.vehiclerental.controller;



import com.example.vehiclerental.dto.LoginRequest;
import com.example.vehiclerental.dto.LoginResponse;
import com.example.vehiclerental.model.User;
import com.example.vehiclerental.service.UserService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    /**
     * Register a new user
     */
    @CrossOrigin(origins = "*")
    @PostMapping("/register")
    public ResponseEntity<?> register(@Valid @RequestBody User user) {
        // TODO: add duplicate email check in service
        User saved = userService.register(user);
        return ResponseEntity.ok(saved);
    }

    /**
     * Find a user by email
     */
    @GetMapping("/by-email")
    public ResponseEntity<?> byEmail(@RequestParam String email) {
        Optional<User> u = userService.findByEmail(email);
        return u.map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    /**
     * Get user by ID
     */
    @CrossOrigin(origins = "*")
    @GetMapping("/{id}")
    public ResponseEntity<User> getUserById(@PathVariable Long id) {
        Optional<User> user = userService.findById(id);
        return user.map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    /**
     * User login
     */
    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(@RequestBody LoginRequest request) {
        var result = (request.getUsername() != null && !request.getUsername().isBlank())
                ? userService.loginByUsername(request.getUsername(), request.getPassword())
                : userService.loginByEmail(request.getEmail(), request.getPassword());
        return result
                .map(user -> {
                    String redirectUrl = userService.getRedirectUrl(user);
                    return ResponseEntity.ok(
                            new LoginResponse(
                                    user.getId(),
                                    user.getEmail(),
                                    user.getRole(),
                                    redirectUrl,
                                    user.getName(),
                                    user.getUsername(),
                                    user.getAddress(),
                                    user.getContactNumber()
                            )
                    );
                })
                .orElseGet(() -> ResponseEntity
                        .status(401)
                        .body(new LoginResponse(null, request.getEmail(), "INVALID", null, null, null, null, null))
                );
    }

    /**
     * Update user profile
     */
    @CrossOrigin(origins = "*")
    @PutMapping("/{id}")
    public ResponseEntity<User> update(@PathVariable Long id, @RequestBody User updated) {
        Optional<User> existing = userService.findById(id);
        if (existing.isEmpty()) return ResponseEntity.notFound().build();

        User user = existing.get();
        user.setName(updated.getName());
        user.setUsername(updated.getUsername());
        user.setEmail(updated.getEmail());
        user.setAddress(updated.getAddress());
        user.setContactNumber(updated.getContactNumber());
        if (updated.getPassword() != null && !updated.getPassword().isBlank()) {
            user.setPassword(updated.getPassword());
        }
        return ResponseEntity.ok(userService.save(user));
    }

}
