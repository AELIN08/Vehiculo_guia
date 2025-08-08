package com.aerodesign.vehiculo_guia.service;

import com.aerodesign.vehiculo_guia.dto.GpsDataDTO;
import com.aerodesign.vehiculo_guia.model.GpsData;
import com.aerodesign.vehiculo_guia.repository.GpsDataRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.LinkedList;
import java.util.List;

@Service
public class GpsService {

    private final GpsDataRepository gpsDataRepository;

    private static final int N = 5;
    private final LinkedList<GpsDataDTO> history = new LinkedList<>();

    @Autowired
    public GpsService(GpsDataRepository gpsDataRepository) {
        this.gpsDataRepository = gpsDataRepository;
    }

    public GpsData guardar(GpsDataDTO dto) {
        if (history.size() >= N) history.poll();
        history.add(dto);

        GpsDataDTO promedio = calcularPromedio();

        GpsData data = GpsData.builder()
                .latitud(promedio.getLatitud())
                .longitud(promedio.getLongitud())
                .altitud(promedio.getAltitud())
                .velocidad(promedio.getVelocidad())
                .timestamp(LocalDateTime.now())
                .build();

        return gpsDataRepository.save(data);
    }

    private GpsDataDTO calcularPromedio() {
        double lat = 0, lon = 0, alt = 0, vel = 0;
        for (GpsDataDTO d : history) {
            lat += d.getLatitud();
            lon += d.getLongitud();
            alt += d.getAltitud();
            vel += d.getVelocidad();
        }
        int size = history.size();
        return new GpsDataDTO(lat / size, lon / size, alt / size, vel / size);
    }

    public GpsData obtenerUltimo() {
        List<GpsData> todos = gpsDataRepository.findAll();
        return todos.isEmpty() ? null : todos.get(todos.size() - 1);
    }

    public List<GpsData> obtenerTodos() {
        return gpsDataRepository.findAll();
    }
}
