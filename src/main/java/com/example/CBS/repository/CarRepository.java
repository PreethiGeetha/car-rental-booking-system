package com.example.CBS.repository;
// repository/CarRepository.java
import com.example.CBS.entity.Car;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CarRepository extends JpaRepository<Car, Long> {
    java.util.List<Car> findByAvailableTrue();
}
