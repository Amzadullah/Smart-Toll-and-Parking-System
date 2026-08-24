package com.example.smartparking.repository;
import com.example.smartparking.entity.TollRate;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;
public interface TollRateRepository extends JpaRepository<TollRate,Long>{ Optional<TollRate> findByVehicleType(String vehicleType); }