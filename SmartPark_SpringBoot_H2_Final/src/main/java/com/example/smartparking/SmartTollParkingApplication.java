package com.example.smartparking;

import com.example.smartparking.entity.ParkingSlot;
import com.example.smartparking.entity.TollRate;
import com.example.smartparking.entity.Vehicle;
import com.example.smartparking.repository.ParkingSlotRepository;
import com.example.smartparking.repository.TollRateRepository;
import com.example.smartparking.repository.VehicleRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class SmartTollParkingApplication {
    public static void main(String[] args) {
        SpringApplication.run(SmartTollParkingApplication.class, args);
    }

    @Bean
    CommandLineRunner seedData(VehicleRepository vehicles, ParkingSlotRepository slots, TollRateRepository rates) {
        return args -> {
            if (rates.count() == 0) {
                rates.save(new TollRate("CAR", 100));
                rates.save(new TollRate("BUS", 200));
                rates.save(new TollRate("TRUCK", 250));
                rates.save(new TollRate("MOTORCYCLE", 50));
            }
            if (slots.count() == 0) {
                for (int i = 1; i <= 8; i++) slots.save(new ParkingSlot("A-0" + i));
                for (int i = 1; i <= 4; i++) slots.save(new ParkingSlot("B-0" + i));
            }
            // Vehicles are intentionally NOT pre-created.
            // A vehicle is created automatically when it enters through the Toll / Entry screen.
        };
    }
}
