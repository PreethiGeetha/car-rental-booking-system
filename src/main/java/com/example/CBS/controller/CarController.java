package com.example.CBS.controller;
import com.example.CBS.entity.Car;
import com.example.CBS.service.CarService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@RequestMapping("/api/cars")
@RequiredArgsConstructor
public class CarController {

    private final CarService carService;

    // Everyone (logged in) can browse available cars
    @GetMapping
    public List<Car> getAvailableCars() {
        return carService.getAvailableCars();
    }

    // ADMIN sees all cars, including unavailable ones
    @GetMapping("/all")
    @PreAuthorize("hasRole('ADMIN')")
    public List<Car> getAllCars() {
        return carService.getAllCars();
    }

    @GetMapping("/{carId}")
    public Car getCar(@PathVariable Long carId) {
        return carService.getCarById(carId);
    }

    // ADMIN adds a new car with image
    @PostMapping(consumes = "multipart/form-data")
    @PreAuthorize("hasRole('ADMIN')")
    public Car addCar(
            @RequestParam String brand,
            @RequestParam String model,
            @RequestParam int year,
            @RequestParam double pricePerDay,
            @RequestParam MultipartFile image
    ) throws Exception {
        return carService.addCar(brand, model, year, pricePerDay, image);
    }

    // ADMIN updates a car (all fields optional except carId, image optional)
    @PutMapping(value = "/{carId}", consumes = "multipart/form-data")
    @PreAuthorize("hasRole('ADMIN')")
    public Car updateCar(
            @PathVariable Long carId,
            @RequestParam(required = false) String brand,
            @RequestParam(required = false) String model,
            @RequestParam(required = false, defaultValue = "0") int year,
            @RequestParam(required = false, defaultValue = "0") double pricePerDay,
            @RequestParam(required = false) Boolean available,
            @RequestParam(required = false) MultipartFile image
    ) throws Exception {
        return carService.updateCar(carId, brand, model, year, pricePerDay, available, image);
    }

    // ADMIN deletes a car
    @DeleteMapping("/{carId}")
    @PreAuthorize("hasRole('ADMIN')")
    public String deleteCar(@PathVariable Long carId) {
        carService.deleteCar(carId);
        return "Car deleted successfully";
    }
}
