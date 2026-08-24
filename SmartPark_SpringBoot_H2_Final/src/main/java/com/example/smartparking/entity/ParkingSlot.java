package com.example.smartparking.entity;
import jakarta.persistence.*;
@Entity
public class ParkingSlot {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @Column(unique=true) private String slotNumber;
 private boolean occupied=false;
 public ParkingSlot(){} public ParkingSlot(String slotNumber){this.slotNumber=slotNumber;}
 public Long getId(){return id;} public String getSlotNumber(){return slotNumber;} public void setSlotNumber(String v){slotNumber=v;}
 public boolean isOccupied(){return occupied;} public void setOccupied(boolean v){occupied=v;}
}