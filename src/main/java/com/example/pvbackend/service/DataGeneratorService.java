package com.example.pvbackend.service;

import com.example.pvbackend.model.Measurement;
import com.example.pvbackend.repository.MeasurementRepository;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class DataGeneratorService {

    private final MeasurementRepository repository;

    private double energyCounter = 0.0;

    public DataGeneratorService(MeasurementRepository repository) {
        this.repository = repository;
    }

    @Scheduled(fixedRate = 10000) // uruchamia się co 10 sekund
    public void generateData() {

        System.out.println("SCHEDULER DZIALA");

        // aktualny czas
        LocalDateTime now = LocalDateTime.now();

        // symulacja danych PV
        double power = Math.round(Math.random() * 5000); // moc chwilowa (W)

        double voltage = Math.round(230 + (Math.random() * 4 - 2)); // napięcie ~230V +-2

        double current = Math.round((power / voltage) * 10.0) / 10.0; // prąd (1 miejsce po przecinku)

        double temperature = Math.round(15 + Math.random() * 15); // temperatura 15-30°C bez przecinka

        // energia narastająco (kWh)
        energyCounter += power * (1.0 / 60.0) / 1000.0;
        energyCounter = Math.round(energyCounter * 10.0) / 10.0; // 1 miejsce po przecinku

        // tworzenie obiektu encji
        Measurement m = new Measurement();

        m.setTimestamp(now);
        m.setPowerW(power);
        m.setVoltageV(voltage);
        m.setCurrentA(current);
        m.setTemperatureC(temperature);
        m.setEnergyKwh(energyCounter);

        m.setSource("SIM");

        // zapis do bazy
        repository.save(m);
    }
}