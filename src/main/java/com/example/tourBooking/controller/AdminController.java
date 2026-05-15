package com.example.tourBooking.controller;

import org.springframework.web.bind.annotation.*;

import com.example.tourBooking.entity.Booking;
import com.example.tourBooking.repository.BookingRepository;

import java.util.List;

@RestController
@RequestMapping("/api/admin")
@CrossOrigin("*")
public class AdminController {

    private final BookingRepository bookingRepository;

    public AdminController(
            BookingRepository bookingRepository
    ) {

        this.bookingRepository = bookingRepository;

    }

    // GET ALL BOOKINGS
    @GetMapping("/bookings")
    public List<Booking> getBookings() {

        return bookingRepository.findAll();

    }

    // APPROVE BOOKING
    @PutMapping("/approve/{id}")
    public String approveBooking(
            @PathVariable Long id
    ) {

        Booking booking =
                bookingRepository.findById(id).orElseThrow();

        booking.setStatus("APPROVED");

        bookingRepository.save(booking);

        return "Booking Approved";

    }

    // REJECT BOOKING
    @PutMapping("/reject/{id}")
    public String rejectBooking(
            @PathVariable Long id
    ) {

        Booking booking =
                bookingRepository.findById(id).orElseThrow();

        booking.setStatus("REJECTED");

        bookingRepository.save(booking);

        return "Booking Rejected";

    }
}