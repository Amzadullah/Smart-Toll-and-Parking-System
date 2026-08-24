package com.example.smartparking.entity;
import jakarta.persistence.*;
@Entity
public class Vehicle {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @Column(unique=true) private String numberPlate;
 private String type;
 private String ownerName;
 public Vehicle() {}
 public Vehicle(String numberPlate,String type,String ownerName){this.numberPlate=numberPlate;this.type=type;this.ownerName=ownerName;}
 public Long getId(){return id;} public String getNumberPlate(){return numberPlate;} public void setNumberPlate(String v){numberPlate=v;}
 public String getType(){return type;} public void setType(String v){type=v;}
 public String getOwnerName(){return ownerName;} public void setOwnerName(String v){ownerName=v;}
}