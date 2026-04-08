package com.agriconnect.agriconnect_backend;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@ComponentScan(basePackages = "com.agriconnect.agriconnect_backend")
public class AgriConnectBackendApplication {

    public static void main(String[] args) {
        SpringApplication.run(AgriConnectBackendApplication.class, args);
    }
}
