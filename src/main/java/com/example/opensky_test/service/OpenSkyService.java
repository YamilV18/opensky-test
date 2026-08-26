package com.example.opensky_test.service;

import com.example.opensky_test.model.OpenSkyResponse;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class OpenSkyService {
    private final RestTemplate restTemplate = new RestTemplate();

    public void obtenerVuelosEnTiempoReal() {
        // Endpoint público para obtener todos los estados de vuelos globales
        String url = "https://opensky-network.org/api/states/all";

        try {
            OpenSkyResponse response = restTemplate.getForObject(url, OpenSkyResponse.class);

            if (response != null && response.getStates() != null) {
                System.out.println("Timestamp del reporte: " + response.getTime());
                System.out.println("Total de aeronaves detectadas: " + response.getStates().size());

                // Imprimir los primeros 5 vuelos de ejemplo
                response.getStates().stream().limit(5).forEach(vuelo -> {
                    String icao24 = (String) vuelo.get(0);
                    String callsign = vuelo.get(1) != null ? ((String) vuelo.get(1)).trim() : "N/D";
                    String originCountry = (String) vuelo.get(2);
                    Double longitude = (Double) vuelo.get(5);
                    Double latitude = (Double) vuelo.get(6);

                    System.out.println(String.format("Avión [ICAO: %s, Callsign: %s, País: %s] - Coordenadas: (Lat: %s, Lon: %s)", 
                        icao24, callsign, originCountry, latitude, longitude));
                });
            } else {
                System.out.println("No se obtuvieron datos o se alcanzó el límite de peticiones.");
            }
        } catch (Exception e) {
            System.err.println("Error al consultar la API de OpenSky: " + e.getMessage());
        }
    }
}
