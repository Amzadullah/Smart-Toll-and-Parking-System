package com.example.smartparking.repository;

import com.example.smartparking.entity.ParkingRecord;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.*;

public interface ParkingRecordRepository extends JpaRepository<ParkingRecord, Long> {
    Optional<ParkingRecord> findFirstByNumberPlateAndActiveTrue(String numberPlate);
    List<ParkingRecord> findAllByOrderByIdDesc();
    long countByActiveTrue();
}
