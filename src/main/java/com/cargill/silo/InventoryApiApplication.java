package com.cargill.silo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * The main entry point for the Spring Boot application.
 * The @SpringBootApplication annotation enables auto-configuration and component scanning.
 */
@SpringBootApplication
public class InventoryApiApplication {

    /**
     * The main method which is used to run the application.
     * @param args Command line arguments.
     */
    public static void main(String[] args) {
        SpringApplication.run(InventoryApiApplication.class, args);
    }

}
