package com.example.smartparking.controller;

import com.example.smartparking.entity.*;
import com.example.smartparking.repository.*;
import com.example.smartparking.service.ParkingService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.util.*;
import java.util.stream.Collectors;

@Controller
public class HomeController {
    private final VehicleRepository vehicleRepository;
    private final ParkingSlotRepository slotRepository;
    private final ParkingRecordRepository recordRepository;
    private final TollRateRepository tollRateRepository;
    private final ParkingService parkingService;

    public HomeController(VehicleRepository vehicleRepository, ParkingSlotRepository slotRepository,
                          ParkingRecordRepository recordRepository, TollRateRepository tollRateRepository,
                          ParkingService parkingService) {
        this.vehicleRepository = vehicleRepository;
        this.slotRepository = slotRepository;
        this.recordRepository = recordRepository;
        this.tollRateRepository = tollRateRepository;
        this.parkingService = parkingService;
    }

    @GetMapping("/")
    public String home(Model model) {
        List<ParkingRecord> records = recordRepository.findAllByOrderByIdDesc();
        List<ParkingSlot> slots = slotRepository.findAll();

        // Main Vehicle List = only vehicles currently inside the parking.
        Set<String> activePlates = records.stream()
                .filter(ParkingRecord::isActive)
                .map(ParkingRecord::getNumberPlate)
                .collect(Collectors.toSet());
        List<Vehicle> activeVehicles = vehicleRepository.findAll().stream()
                .filter(v -> activePlates.contains(v.getNumberPlate()))
                .toList();

        Map<String, String> activePlateBySlot = new HashMap<>();
        Map<String, String> activeSlotByPlate = new HashMap<>();
        records.stream().filter(ParkingRecord::isActive).forEach(r -> {
            activePlateBySlot.put(r.getSlotNumber(), r.getNumberPlate());
            activeSlotByPlate.put(r.getNumberPlate(), r.getSlotNumber());
        });

        long occupied = records.stream().filter(ParkingRecord::isActive).count();
        long available = slots.stream().filter(s -> !s.isOccupied()).count();
        long totalSlots = slots.size();
        double revenue = records.stream().filter(r -> !r.isActive()).mapToDouble(ParkingRecord::getFee).sum();

        model.addAttribute("vehicles", activeVehicles);
        model.addAttribute("allVehicles", vehicleRepository.findAll());
        model.addAttribute("slots", slots);
        model.addAttribute("records", records);
        model.addAttribute("rates", tollRateRepository.findAll());
        model.addAttribute("occupied", occupied);
        model.addAttribute("available", available);
        model.addAttribute("totalSlots", totalSlots);
        model.addAttribute("utilization", totalSlots == 0 ? 0 : Math.round((occupied * 100.0) / totalSlots));
        model.addAttribute("revenue", revenue);
        model.addAttribute("activePlateBySlot", activePlateBySlot);
        model.addAttribute("activeSlotByPlate", activeSlotByPlate);
        return "index";
    }

    @PostMapping("/entry")
    public String entry(@RequestParam String numberPlate,
                         @RequestParam(defaultValue = "CAR") String vehicleType,
                         @RequestParam(defaultValue = "") String ownerName, Model model) {
        String result = parkingService.enterVehicle(numberPlate, vehicleType, ownerName);
        model.addAttribute("notice", result);
        return home(model);
    }

    @PostMapping("/exit")
    public String exit(@RequestParam String slotNumber, Model model) {
        String result = parkingService.exitVehicle(slotNumber);
        model.addAttribute("notice", result);
        return home(model);
    }

    @PostMapping("/rate")
    public String updateRate(@RequestParam Long id, @RequestParam double rate, Model model) {
        TollRate tollRate = tollRateRepository.findById(id).orElse(null);
        if (tollRate == null) {
            model.addAttribute("notice", "Toll rate was not found.");
        } else if (rate < 0) {
            model.addAttribute("notice", "Toll rate cannot be negative.");
        } else {
            tollRate.setRate(rate);
            tollRateRepository.save(tollRate);
            model.addAttribute("notice", "RATE_OK:" + tollRate.getVehicleType() + ":" + rate);
        }
        return home(model);
    }
}
