package com.aerodesign.vehiculo_guia.service;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Service
public class ControlService {

    private static final Logger logger = LoggerFactory.getLogger(ControlService.class);

    // Dirección IP del ESP32 en la red local
    private static final String ESP32_URL_BASE = "http://192.168.1.100";

    public void enviarComandoAlEsp32(String accion) {
        if (accion == null || accion.isEmpty()) {
            logger.warn("Acción vacía o nula, no se enviará al ESP32.");
            return;
        }

        String url = ESP32_URL_BASE + "/control?accion=" + accion;
        RestTemplate restTemplate = new RestTemplate();

        try {
            String respuesta = restTemplate.getForObject(url, String.class);
            logger.info("Comando '{}' enviado al ESP32. Respuesta: {}", accion, respuesta);
        } catch (Exception e) {
            logger.error("Error al comunicar con el ESP32 en URL: {}. Error: {}", url, e.getMessage());
        }
    }
}

