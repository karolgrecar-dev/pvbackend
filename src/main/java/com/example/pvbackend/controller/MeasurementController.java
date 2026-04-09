package com.example.pvbackend.controller;

import com.example.pvbackend.model.Measurement;
import com.example.pvbackend.repository.MeasurementRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/measurements")
public class MeasurementController {

    private final MeasurementRepository repository;

    public MeasurementController(MeasurementRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<Measurement> getAllMeasurements() {
        return repository.findAll();
    }

    @GetMapping("/sim")
    public List<Measurement> getSimData() {
        return repository.findBySource("SIM");
    }

    @GetMapping("/esp32")
    public List<Measurement> getEsp32Data() {
        return repository.findBySource("ESP32");
    }

    @PostMapping("/esp32")
    public Measurement addEsp32Measurement(@RequestBody Measurement measurement) {

        measurement.setSource("ESP32");
        measurement.setTimestamp(java.time.LocalDateTime.now());

        return repository.save(measurement);
    }
}