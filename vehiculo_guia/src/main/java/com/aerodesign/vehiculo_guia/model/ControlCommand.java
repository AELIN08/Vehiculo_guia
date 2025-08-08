package com.aerodesign.vehiculo_guia.model;

import lombok.*;

/**
 * Modelo que representa un comando de control para el vehículo.
 * Este comando no será persistido en la base de datos, se usará de manera transitoria.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ControlCommand {

    private String accion;  // El comando de movimiento (adelante, atras, etc.)


    private boolean consumido; // Estado del comando (si ya fue procesado por el ESP32)

}
