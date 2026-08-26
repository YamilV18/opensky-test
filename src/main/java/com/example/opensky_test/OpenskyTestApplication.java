package com.example.opensky_test;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import com.example.opensky_test.service.OpenSkyService;

@SpringBootApplication
public class OpenskyTestApplication {

	public static void main(String[] args) {
		SpringApplication.run(OpenskyTestApplication.class, args);
	}

	@Bean
    CommandLineRunner runner(OpenSkyService openSkyService) {
        return args -> {
            System.out.println("=== CONSULTANDO OPENSKY NETWORK ===");
            openSkyService.obtenerVuelosEnTiempoReal();
        };
    }

}
