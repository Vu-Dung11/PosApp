package com.example.saleapp;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.CrossOrigin;

@SpringBootApplication

public class SaleappApplication {

    public static void main(String[] args) {
        SpringApplication.run(
                SaleappApplication.class,
                args);
    }

}
