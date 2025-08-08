package com.aerodesign.vehiculo_guia.model;
/**
 * Modelo de datos que representa la información obtenida de un módulo GPS.
 * Incluye latitud, longitud, altitud, velocidad y la fecha del dato recibido.
 *
 * Esta clase es utilizada para la deserialización de datos JSON, así como para
 * transferir la información entre el backend y el frontend.
 */

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class GpsData {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private double latitud;
    private double longitud;
    private double altitud;
    private double velocidad;

    private LocalDateTime timestamp;  // Usamos LocalDateTime para fecha y hora
}
