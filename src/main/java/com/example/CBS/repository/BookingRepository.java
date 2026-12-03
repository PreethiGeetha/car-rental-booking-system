// repository/BookingRepository.java
package com.example.CBS.repository;

import com.example.CBS.entity.Booking;
import org.springframework.data.jpa.repository.JpaRepository;
import java.time.LocalDate;
import java.util.List;

public interface BookingRepository extends JpaRepository<Booking, Long> {

    // Overlap check: find any existing booking for this car that overlaps the requested dates
    @org.springframework.data.jpa.repository.Query(
            "SELECT b FROM Booking b WHERE b.car.id = :carId " +
                    "AND b.status IN ('PENDING','APPROVED') " +
                    "AND b.startDate <= :endDate AND b.endDate >= :startDate"
    )
    List<Booking> findOverlappingBookings(Long carId, LocalDate startDate, LocalDate endDate);
}