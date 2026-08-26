package com.example.opensky_test.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.opensky_test.service.OpenSkyService;

@RestController
public class OpenSkyController {
    private final OpenSkyService openSkyService;

    public OpenSkyController(OpenSkyService openSkyService) {
        this.openSkyService = openSkyService;
    }

    @GetMapping("/probar-vuelos")
    public String probarVuelos() {
        openSkyService.obtenerVuelosEnTiempoReal();
        return "¡Petición enviada! Revisa la consola de tu VS Code para ver los resultados.";
    }
}
