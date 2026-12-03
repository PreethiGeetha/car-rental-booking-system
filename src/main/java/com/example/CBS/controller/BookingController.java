package com.example.CBS.controller;

import com.example.CBS.config.CustomUserDetails;
import com.example.CBS.dto.BookingResponse;
import com.example.CBS.entity.Booking;
import com.example.CBS.enums.BookingStatus;
import com.example.CBS.service.BookingService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/bookings")
@RequiredArgsConstructor
public class BookingController {

    private final BookingService bookingService;

    // CUSTOMER creates a booking (with ID proof upload)
    @PostMapping(consumes = "multipart/form-data")
    public BookingResponse book(
            @RequestParam Long carId,
            @RequestParam String startDate,
            @RequestParam String endDate,
            @RequestParam MultipartFile idProof,
            @AuthenticationPrincipal CustomUserDetails principal
    ) throws Exception {
        Booking booking = bookingService.createBooking(
                principal.getUser().getId(),
                carId,
                LocalDate.parse(startDate),
                LocalDate.parse(endDate),
                idProof,
                principal.getUser()
        );
        return BookingResponse.fromEntity(booking);
    }

    // CUSTOMER views their own bookings
    @GetMapping("/my")
    public List<BookingResponse> myBookings(
            @AuthenticationPrincipal CustomUserDetails principal
    ) {
        return bookingService.getBookingsForUser(principal.getUser().getId())
                .stream()
                .map(BookingResponse::fromEntity)
                .toList();
    }

    // ADMIN views all bookings
    @GetMapping
    @PreAuthorize("hasRole('ADMIN')")
    public List<BookingResponse> allBookings() {
        return bookingService.getAllBookings()
                .stream()
                .map(BookingResponse::fromEntity)
                .toList();
    }

    // ADMIN updates booking status (approve/reject/complete/cancel)
    @PatchMapping("/{bookingId}/status")
    @PreAuthorize("hasRole('ADMIN')")
    public BookingResponse updateStatus(
            @PathVariable Long bookingId,
            @RequestParam BookingStatus status
    ) {
        Booking booking = bookingService.updateStatus(bookingId, status);
        return BookingResponse.fromEntity(booking);
    }
}