package com.example.vehiclerental.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

@Entity
@Table(name = "users")
public class User {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Full name
    @NotBlank @Size(min=3)
    @Column(name = "name")
    private String name;

    // Unique handle used for login
    @Column(name = "username")
    private String username;

    @NotBlank @Email
    private String email;

    @NotBlank @Size(min=6)
    private String password;

    @NotBlank
    private String role;

    // Optional profile info
    private String address;
    @Column(name = "contact_number")
    private String contactNumber;

    public User() {}

    public User(Long id, String name, String username, String email, String password, String role) {
        this.id = id; this.name = name; this.username = username; this.email = email; this.password = password; this.role = role;
    }

    // getters and setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }
    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }
    public String getContactNumber() { return contactNumber; }
    public void setContactNumber(String contactNumber) { this.contactNumber = contactNumber; }
}
