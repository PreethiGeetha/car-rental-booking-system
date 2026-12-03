package com.example.CBS.service;

import com.example.CBS.entity.Booking;
import com.example.CBS.entity.Car;
import com.example.CBS.entity.User;
import com.example.CBS.enums.BookingStatus;
import com.example.CBS.repository.BookingRepository;
import com.example.CBS.repository.CarRepository;
import com.example.CBS.util.FileStorageUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class BookingService {

    private final BookingRepository bookingRepository;
    private final CarRepository carRepository;
    private final FileStorageUtil fileStorageUtil;

    public Booking createBooking(Long userId, Long carId, LocalDate start, LocalDate end,
                                 MultipartFile idProof, User user) throws IOException {

        Car car = carRepository.findById(carId)
                .orElseThrow(() -> new RuntimeException("Car not found"));

        List<Booking> overlaps = bookingRepository.findOverlappingBookings(carId, start, end);
        if (!overlaps.isEmpty()) {
            throw new RuntimeException("Car is already booked for these dates");
        }

        String idProofPath = fileStorageUtil.storeFile(idProof);

        Booking booking = new Booking();
        booking.setUser(user);
        booking.setCar(car);
        booking.setStartDate(start);
        booking.setEndDate(end);
        booking.setStatus(BookingStatus.PENDING);
        booking.setCustomerIdProofPath(idProofPath);

        return bookingRepository.save(booking);
    }

    public Booking updateStatus(Long bookingId, BookingStatus status) {
        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new RuntimeException("Booking not found"));
        booking.setStatus(status);
        return bookingRepository.save(booking);
    }

    public List<Booking> getBookingsForUser(Long userId) {
        return bookingRepository.findAll().stream()
                .filter(b -> b.getUser().getId().equals(userId))
                .toList();
    }

    public List<Booking> getAllBookings() {
        return bookingRepository.findAll();
    }
}