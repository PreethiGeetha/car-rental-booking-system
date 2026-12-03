package com.example.CBS.entity;
import jakarta.persistence.*;
import lombok.Data;

    @Entity
    @Table(name = "cars")
    @Data
    public class Car {
        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;

        private String brand;
        private String model;
        private int year;
        private double pricePerDay;
        private boolean available = true;
        private String imagePath; // car's photo
    }

