package com.aerodesign.vehiculo_guia.service;

import com.aerodesign.vehiculo_guia.model.GpsData;
import java.util.LinkedList;
import java.util.Queue;

public class GpsSmoother {

    private static final int WINDOW_SIZE = 5;
    private final Queue<GpsData> window = new LinkedList<>();

    public GpsData addNewData(GpsData newData) {
        if (window.size() >= WINDOW_SIZE) {
            window.poll();  // Elimina el dato más antiguo
        }
        window.add(newData);

        // Promediar
        double sumLat = 0.0;
        double sumLon = 0.0;
        double sumVel = 0.0;
        for (GpsData data : window) {
            sumLat += data.getLatitud();
            sumLon += data.getLongitud();
            sumVel += data.getVelocidad();
        }

        int size = window.size();
        GpsData averaged = new GpsData();
        averaged.setLatitud(sumLat / size);
        averaged.setLongitud(sumLon / size);
        averaged.setVelocidad(sumVel / size);
        averaged.setTimestamp(newData.getTimestamp()); // Conserva el tiempo del dato nuevo

        return averaged;
    }
}
