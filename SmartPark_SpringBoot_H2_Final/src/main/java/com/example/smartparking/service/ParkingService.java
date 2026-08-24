package com.example.smartparking.service;

import com.example.smartparking.entity.*;
import com.example.smartparking.repository.*;
import org.springframework.stereotype.Service;
import java.time.Duration;
import java.time.LocalDateTime;

@Service
public class ParkingService {
    private final VehicleRepository vehicleRepository;
    private final ParkingSlotRepository slotRepository;
    private final ParkingRecordRepository recordRepository;
    private final TollRateRepository tollRateRepository;

    public ParkingService(VehicleRepository vehicleRepository, ParkingSlotRepository slotRepository,
                          ParkingRecordRepository recordRepository, TollRateRepository tollRateRepository) {
        this.vehicleRepository = vehicleRepository;
        this.slotRepository = slotRepository;
        this.recordRepository = recordRepository;
        this.tollRateRepository = tollRateRepository;
    }

    public String enterVehicle(String plate, String vehicleType, String ownerName) {
        String cleanPlate = plate == null ? "" : plate.trim().toUpperCase();
        if (cleanPlate.isBlank()) return "Please enter a vehicle number plate.";
        String cleanType = vehicleType == null ? "CAR" : vehicleType.trim().toUpperCase();
        Vehicle vehicle = vehicleRepository.findByNumberPlate(cleanPlate).orElse(null);
        if (vehicle == null) {
            vehicle = new Vehicle(cleanPlate, cleanType, ownerName == null ? "" : ownerName.trim());
            vehicle = vehicleRepository.save(vehicle);
        } else if (!cleanType.equals(vehicle.getType())) {
            vehicle.setType(cleanType);
            vehicleRepository.save(vehicle);
        }
        if (recordRepository.findFirstByNumberPlateAndActiveTrue(cleanPlate).isPresent()) {
            return "This vehicle is already inside the parking area.";
        }

        ParkingSlot slot = slotRepository.findFirstByOccupiedFalseOrderBySlotNumberAsc().orElse(null);
        if (slot == null) return "Parking is full. No slot is available.";

        double toll = tollRateRepository.findByVehicleType(vehicle.getType().toUpperCase())
                .map(TollRate::getRate).orElse(0.0);
        slot.setOccupied(true);
        slotRepository.save(slot);
        recordRepository.save(new ParkingRecord(cleanPlate, slot.getSlotNumber(), vehicle.getType(), toll));
        return "ENTRY_OK:" + slot.getSlotNumber() + ":" + toll;
    }

    public String exitVehicle(String slotNumber) {
        ParkingSlot slot = slotRepository.findBySlotNumber(slotNumber).orElse(null);
        if (slot == null || !slot.isOccupied()) return "This parking slot is already available.";

        ParkingRecord record = recordRepository.findAllByOrderByIdDesc().stream()
                .filter(r -> r.isActive() && r.getSlotNumber().equals(slotNumber))
                .findFirst().orElse(null);
        if (record == null) return "No active vehicle was found in this slot.";

        long minutes = Math.max(1, Duration.between(record.getEntryTime(), LocalDateTime.now()).toMinutes());
        double parkingFee = Math.ceil(minutes / 60.0) * 30.0;
        record.checkout(parkingFee);
        recordRepository.save(record);

        slot.setOccupied(false);
        slotRepository.save(slot);
        return "EXIT_OK:" + record.getNumberPlate() + ":" + record.getFee();
    }
}
