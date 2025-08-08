package com.aerodesign.vehiculo_guia.dto;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class GpsDataDTO {

    private double latitud;
    private double longitud;
    private double altitud;
    private double velocidad;
}
