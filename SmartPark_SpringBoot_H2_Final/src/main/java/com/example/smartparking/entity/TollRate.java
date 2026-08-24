package com.example.smartparking.entity;
import jakarta.persistence.*;
@Entity
public class TollRate {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @Column(unique=true) private String vehicleType;
 private double rate;
 public TollRate(){} public TollRate(String t,double r){vehicleType=t;rate=r;}
 public Long getId(){return id;} public String getVehicleType(){return vehicleType;} public void setVehicleType(String v){vehicleType=v;}
 public double getRate(){return rate;} public void setRate(double v){rate=v;}
}