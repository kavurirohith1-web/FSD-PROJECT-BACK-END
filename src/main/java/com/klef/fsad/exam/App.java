package com.klef.fsad.exam;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.*;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.Date;

@SpringBootApplication
public class App implements CommandLineRunner {

    @Autowired
    private VehicleRepository repo;

    public static void main(String[] args) {
        SpringApplication.run(App.class, args);
    }

    @Override
    public void run(String... args) {

        // INSERT
        Vehicle v = new Vehicle();
        v.setName("Car");
        v.setDescription("4 Wheeler");
        v.setStatus("Available");
        v.setDate(new Date());

        repo.save(v);
        System.out.println("Inserted!");

        // UPDATE using HQL
        int rows = repo.updateVehicle("Updated Car", "Sold", v.getId());
        System.out.println("Updated Rows: " + rows);
    }
}