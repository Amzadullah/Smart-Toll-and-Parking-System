package com.example.smartparking.repository;

import com.example.smartparking.entity.ParkingSlot;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface ParkingSlotRepository extends JpaRepository<ParkingSlot, Long> {
    List<ParkingSlot> findByOccupiedFalseOrderBySlotNumberAsc();
    Optional<ParkingSlot> findFirstByOccupiedFalseOrderBySlotNumberAsc();
    Optional<ParkingSlot> findBySlotNumber(String slotNumber);
}
