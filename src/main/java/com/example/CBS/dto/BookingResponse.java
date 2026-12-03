package com.example.CBS.dto;

import com.example.CBS.entity.Booking;
import com.example.CBS.enums.BookingStatus;
import lombok.Data;

import java.time.LocalDate;

@Data
public class BookingResponse {

    private Long id;
    private LocalDate startDate;
    private LocalDate endDate;
    private BookingStatus status;
    private String customerIdProofPath;

    // Safe car details only
    private Long carId;
    private String carBrand;
    private String carModel;
    private double pricePerDay;

    // Safe user details only (no password!)
    private Long userId;
    private String userName;
    private String userEmail;

    // Converts a Booking entity into this safe DTO
    public static BookingResponse fromEntity(Booking booking) {
        BookingResponse dto = new BookingResponse();
        dto.setId(booking.getId());
        dto.setStartDate(booking.getStartDate());
        dto.setEndDate(booking.getEndDate());
        dto.setStatus(booking.getStatus());
        dto.setCustomerIdProofPath(booking.getCustomerIdProofPath());

        dto.setCarId(booking.getCar().getId());
        dto.setCarBrand(booking.getCar().getBrand());
        dto.setCarModel(booking.getCar().getModel());
        dto.setPricePerDay(booking.getCar().getPricePerDay());

        dto.setUserId(booking.getUser().getId());
        dto.setUserName(booking.getUser().getName());
        dto.setUserEmail(booking.getUser().getEmail());

        return dto;
    }
}