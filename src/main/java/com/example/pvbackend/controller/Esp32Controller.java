package com.example.pvbackend.controller;

import com.example.pvbackend.model.Measurement;
import com.example.pvbackend.repository.MeasurementRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class Esp32Controller {

    @Autowired
    private MeasurementRepository repository;

    @PostMapping("/esp32")
    public ResponseEntity<?> receiveData(@RequestBody Measurement m){

        m.setSource("ESP32");

        repository.save(m);

        return ResponseEntity.ok("saved");
    }
}
