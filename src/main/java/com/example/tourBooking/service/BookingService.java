package com.example.tourBooking.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.tourBooking.entity.Booking;
import com.example.tourBooking.repository.BookingRepository;

@Service
public class BookingService {

    private final BookingRepository repo;

    private final EmailService emailService;

    public BookingService(
            BookingRepository repo,
            EmailService emailService
    ) {
        this.repo = repo;
        this.emailService = emailService;
    }

    // SAVE BOOKING
    public Booking saveBooking(
            Booking booking
    ) {

        return repo.save(booking);

    }

    // GET ALL BOOKINGS
    public List<Booking> getAllBookings() {

        return repo.findAll();

    }

    // APPROVE
    public String approveBooking(Long id) {

        Booking booking =
                repo.findById(id).orElseThrow();

        booking.setStatus("APPROVED");

        repo.save(booking);

        emailService.sendMail(

                booking.getEmail(),

                "Booking Approved",

                "Hello "
                        + booking.getName()
                        + ", your booking for "
                        + booking.getPackageTitle()
                        + " is APPROVED ✅"

        );

        return "Booking Approved";
    }

    // REJECT
    public String rejectBooking(Long id) {

        Booking booking =
                repo.findById(id).orElseThrow();

        booking.setStatus("REJECTED");

        repo.save(booking);

        emailService.sendMail(

                booking.getEmail(),

                "Booking Rejected",

                "Hello "
                        + booking.getName()
                        + ", your booking for "
                        + booking.getPackageTitle()
                        + " is REJECTED ❌"

        );

        return "Booking Rejected";
    }
}