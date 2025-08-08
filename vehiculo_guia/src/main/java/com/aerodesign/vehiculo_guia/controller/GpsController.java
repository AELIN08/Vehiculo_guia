package com.aerodesign.vehiculo_guia.controller;

import com.aerodesign.vehiculo_guia.dto.GpsDataDTO;
import com.aerodesign.vehiculo_guia.model.GpsData;
import com.aerodesign.vehiculo_guia.service.GpsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
@CrossOrigin
public class GpsController {

    private final GpsService gpsService;

    private static String modoActual = "AUTONOMO";

    @Autowired
    public GpsController(GpsService gpsService) {
        this.gpsService = gpsService;
    }

    @PostMapping("/gps")
    public ResponseEntity<String> recibirGps(@RequestBody GpsDataDTO dto) {
        GpsData guardado = gpsService.guardar(dto);
        System.out.println("GPS suavizado y guardado: " + guardado);
        return ResponseEntity.ok("GPS recibido y almacenado correctamente");
    }

    @GetMapping("/gps")
    public ResponseEntity<GpsData> obtenerUltimo() {
        GpsData ultimo = gpsService.obtenerUltimo();
        return (ultimo == null)
                ? ResponseEntity.noContent().build()
                : ResponseEntity.ok(ultimo);
    }

    @GetMapping("/gps/historial")
    public List<GpsData> historial() {
        return gpsService.obtenerTodos();
    }

    @GetMapping("/modo")
    public String obtenerModo() {
        return modoActual;
    }

    @PostMapping("/modo")
    public ResponseEntity<String> cambiarModo(@RequestBody String modo) {
        if ("MANUAL".equalsIgnoreCase(modo) || "AUTONOMO".equalsIgnoreCase(modo)) {
            modoActual = modo.toUpperCase();
            return ResponseEntity.ok("Modo cambiado a: " + modoActual);
        }
        return ResponseEntity.badRequest().body("Modo inválido. Usa 'AUTONOMO' o 'MANUAL'.");
    }
}
