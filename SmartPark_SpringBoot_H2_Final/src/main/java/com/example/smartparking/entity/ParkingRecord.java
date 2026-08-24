package com.example.smartparking.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
public class ParkingRecord {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String numberPlate;
    private String slotNumber;
    private String vehicleType;
    private LocalDateTime entryTime;
    private LocalDateTime exitTime;
    private double tollFee;
    private double parkingFee;
    private double fee;
    private boolean active;

    public ParkingRecord() {}

    public ParkingRecord(String numberPlate, String slotNumber, String vehicleType, double tollFee) {
        this.numberPlate = numberPlate;
        this.slotNumber = slotNumber;
        this.vehicleType = vehicleType;
        this.tollFee = tollFee;
        this.entryTime = LocalDateTime.now();
        this.active = true;
    }

    public Long getId() { return id; }
    public String getNumberPlate() { return numberPlate; }
    public String getSlotNumber() { return slotNumber; }
    public String getVehicleType() { return vehicleType; }
    public LocalDateTime getEntryTime() { return entryTime; }
    public LocalDateTime getExitTime() { return exitTime; }
    public double getTollFee() { return tollFee; }
    public double getParkingFee() { return parkingFee; }
    public double getFee() { return fee; }
    public boolean isActive() { return active; }

    public void checkout(double parkingFee) {
        this.exitTime = LocalDateTime.now();
        this.parkingFee = parkingFee;
        this.fee = this.tollFee + parkingFee;
        this.active = false;
    }
}
