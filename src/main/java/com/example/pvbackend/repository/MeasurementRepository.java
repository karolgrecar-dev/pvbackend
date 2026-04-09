package com.example.pvbackend.repository;

import com.example.pvbackend.model.Measurement;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface MeasurementRepository extends JpaRepository<Measurement, Long> {

    List<Measurement> findBySource(String source);

}
