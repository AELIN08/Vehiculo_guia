package com.aerodesign.vehiculo_guia.controller;

import com.aerodesign.vehiculo_guia.model.ControlCommand;
import com.aerodesign.vehiculo_guia.service.ControlService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/control")
public class ControlController {

    private static String modoActual = "AUTONOMO";  // Modo inicial: AUTONOMO o REMOTO

    @Autowired
    private ControlService controlService;

    // Endpoint para cambiar el modo del vehículo
    @PostMapping("/modo")
    public ResponseEntity<String> cambiarModo(@RequestParam String nuevoModo) {
        if (!nuevoModo.equals("AUTONOMO") && !nuevoModo.equals("REMOTO")) {
            return ResponseEntity.badRequest().body("Modo inválido. Usa 'AUTONOMO' o 'REMOTO'.");
        }
        modoActual = nuevoModo;
        return ResponseEntity.ok("Modo cambiado a: " + modoActual);
    }

    // Endpoint para recibir comandos (solo si está en modo REMOTO)
    @PostMapping("/comando")
    public ResponseEntity<String> recibirComando(@RequestBody ControlCommand comando) {
        if ("AUTONOMO".equals(modoActual)) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN)
                    .body("Modo autónomo activo, comandos manuales deshabilitados.");
        }

        // Ejecutar acción si está en modo REMOTO
        controlService.enviarComandoAlEsp32(comando.getAccion());
        return ResponseEntity.ok("Comando procesado: " + comando.getAccion());
    }

    // Para verificar el estado actual del modo
    @GetMapping("/modo")
    public ResponseEntity<String> obtenerModoActual() {
        return ResponseEntity.ok("Modo actual: " + modoActual);
    }
}
