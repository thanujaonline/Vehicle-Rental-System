package com.example.vehiclerental.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

@Entity
@Table(name = "complaints")
public class Complaint {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @NotNull private Long userId;
    // Link complaint to a specific booking
    private Long bookingId;
    @NotBlank private String message;
    private String typeOfComplaint;
    private String descriptionOfIssue;
    private String status = "PENDING";

    public Complaint() {}
    // getters/setters
    public Long getId(){return id;} public void setId(Long i){this.id=i;}
    public Long getUserId(){return userId;} public void setUserId(Long u){this.userId=u;}
    public Long getBookingId(){return bookingId;} public void setBookingId(Long b){this.bookingId=b;}
    public String getMessage(){return message;} public void setMessage(String m){this.message=m;}
    public String getTypeOfComplaint(){return typeOfComplaint;} public void setTypeOfComplaint(String t){this.typeOfComplaint=t;}
    public String getDescriptionOfIssue(){return descriptionOfIssue;} public void setDescriptionOfIssue(String d){this.descriptionOfIssue=d;}
    public String getStatus(){return status;} public void setStatus(String s){this.status=s;}
}
