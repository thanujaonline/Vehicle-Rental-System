package com.example.vehiclerental.dto;


public class LoginResponse {
    private Long id;
    private String email;
    private String role;
    private String redirectUrl;
    private String name;
    private String username;
    private String address;
    private String contactNumber;

    public LoginResponse(Long id, String email, String role, String redirectUrl,
                         String name, String username, String address, String contactNumber) {
        this.id = id;
        this.email = email;
        this.role = role;
        this.redirectUrl = redirectUrl;
        this.name = name;
        this.username = username;
        this.address = address;
        this.contactNumber = contactNumber;
    }

    public Long getId() { return id; }
    public String getEmail() { return email; }
    public String getRole() { return role; }
    public String getRedirectUrl() { return redirectUrl; }
    public String getName() { return name; }
    public String getUsername() { return username; }
    public String getAddress() { return address; }
    public String getContactNumber() { return contactNumber; }
}
