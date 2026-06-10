package com.niit.flight_system;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.persistence.autoconfigure.EntityScan;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication
@ComponentScan(basePackages = {"com.niit.JobLink"}) //
@EnableJpaRepositories(basePackages = "com.niit.JobLink.repository")
@EntityScan(basePackages = "com.niit.JobLink.model")
public class FlightSystemApplication {
    public static void main(String[] args) {

        SpringApplication.run(FlightSystemApplication.class, args);
    }
}