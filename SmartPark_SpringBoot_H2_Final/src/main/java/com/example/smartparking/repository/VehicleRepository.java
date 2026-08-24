package com.example.smartparking.repository;

import com.example.smartparking.entity.Vehicle;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface VehicleRepository extends JpaRepository<Vehicle, Long> {
    Optional<Vehicle> findByNumberPlate(String numberPlate);
}
