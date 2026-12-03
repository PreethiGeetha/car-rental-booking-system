package com.example.CBS.service;
import com.example.CBS.entity.Car;
import com.example.CBS.repository.CarRepository;
import com.example.CBS.util.FileStorageUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CarService {

    private final CarRepository carRepository;
    private final FileStorageUtil fileStorageUtil;

    public Car addCar(String brand, String model, int year, double pricePerDay,
                      MultipartFile image) throws IOException {

        String imagePath = fileStorageUtil.storeFile(image);

        Car car = new Car();
        car.setBrand(brand);
        car.setModel(model);
        car.setYear(year);
        car.setPricePerDay(pricePerDay);
        car.setAvailable(true);
        car.setImagePath(imagePath);

        return carRepository.save(car);
    }

    public Car updateCar(Long carId, String brand, String model, int year,
                         double pricePerDay, Boolean available, MultipartFile image) throws IOException {

        Car car = carRepository.findById(carId)
                .orElseThrow(() -> new RuntimeException("Car not found"));

        if (brand != null) car.setBrand(brand);
        if (model != null) car.setModel(model);
        if (year != 0) car.setYear(year);
        if (pricePerDay != 0) car.setPricePerDay(pricePerDay);
        if (available != null) car.setAvailable(available);
        if (image != null && !image.isEmpty()) {
            car.setImagePath(fileStorageUtil.storeFile(image));
        }

        return carRepository.save(car);
    }

    public void deleteCar(Long carId) {
        if (!carRepository.existsById(carId)) {
            throw new RuntimeException("Car not found");
        }
        carRepository.deleteById(carId);
    }

    public List<Car> getAllCars() {
        return carRepository.findAll();
    }

    public List<Car> getAvailableCars() {
        return carRepository.findByAvailableTrue();
    }

    public Car getCarById(Long carId) {
        return carRepository.findById(carId)
                .orElseThrow(() -> new RuntimeException("Car not found"));
    }
}


