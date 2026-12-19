package com.example.vehiclerental.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

@Entity
@Table(name = "feedback")
public class Feedback {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @NotNull private Long userId;
    @NotNull private Long vehicleId;
    @Min(1) @Max(5) private Integer rating;
    private String comment;

    public Feedback() {}
    // getters/setters
    public Long getId(){return id;} public void setId(Long id){this.id=id;}
    public Long getUserId(){return userId;} public void setUserId(Long u){this.userId=u;}
    public Long getVehicleId(){return vehicleId;} public void setVehicleId(Long v){this.vehicleId=v;}
    public Integer getRating(){return rating;} public void setRating(Integer r){this.rating=r;}
    public String getComment(){return comment;} public void setComment(String c){this.comment=c;}
}
