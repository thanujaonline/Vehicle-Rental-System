package com.example.vehiclerental.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

import java.time.LocalDate;

@Entity
@Table(name = "bookings")
public class Booking {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull private Long userId;
    @NotNull private Long vehicleId;
    @NotNull private LocalDate startDate;
    @NotNull private LocalDate endDate;
    private String status = "CONFIRMED";

    public Booking() {}
    // getters/setters
    public Long getId(){return id;} public void setId(Long id){this.id=id;}
    public Long getUserId(){return userId;} public void setUserId(Long u){this.userId=u;}
    public Long getVehicleId(){return vehicleId;} public void setVehicleId(Long v){this.vehicleId=v;}
    public LocalDate getStartDate(){return startDate;} public void setStartDate(LocalDate d){this.startDate=d;}
    public LocalDate getEndDate(){return endDate;} public void setEndDate(LocalDate d){this.endDate=d;}
    public String getStatus(){return status;} public void setStatus(String s){this.status=s;}
}
