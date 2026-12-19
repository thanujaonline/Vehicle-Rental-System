package com.example.vehiclerental.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

@Entity
@Table(name = "vehicles")
public class Vehicle {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    @Column(name = "brand")
    private String brand;

    @NotBlank
    @Column(name = "model")
    private String model;

    @NotNull
    @DecimalMin(value = "0.0", inclusive = false)
    @Column(name = "price")
    private Double price;

    @Column(name = "available")
    private Boolean available = true;

    @NotBlank
    @Column(name = "vehicle_type")
    private String vehicleType;

    @Column(name = "facilities", columnDefinition = "TEXT")
    private String facilities;

    @Column(name = "location")
    private String location;

    @Column(name = "owner_id")
    private Long owner;

    public Vehicle() {}

    public Vehicle(String brand, String model, Double price, String vehicleType, String facilities, String location, Long owner) {
        this.brand = brand;
        this.model = model;
        this.price = price;
        this.vehicleType = vehicleType;
        this.facilities = facilities;
        this.location = location;
        this.owner = owner;
        this.available = true;
    }

    // Getters and setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getBrand() { return brand; }
    public void setBrand(String brand) { this.brand = brand; }

    public String getModel() { return model; }
    public void setModel(String model) { this.model = model; }

    public Double getPrice() { return price; }
    public void setPrice(Double price) { this.price = price; }

    public Boolean isAvailable() { return available; }
    public void setAvailable(Boolean available) { this.available = available; }

    public String getVehicleType() { return vehicleType; }
    public void setVehicleType(String vehicleType) { this.vehicleType = vehicleType; }

    public String getFacilities() { return facilities; }
    public void setFacilities(String facilities) { this.facilities = facilities; }

    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }

    public Long getOwner() { return owner; }
    public void setOwner(Long owner) { this.owner = owner; }
}
