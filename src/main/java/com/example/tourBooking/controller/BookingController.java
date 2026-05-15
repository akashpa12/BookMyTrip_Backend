package com.example.tourBooking.controller;

import org.springframework.web.bind.annotation.*;

import com.example.tourBooking.entity.Booking;
import com.example.tourBooking.entity.Payment;
import com.example.tourBooking.repository.BookingRepository;
import com.example.tourBooking.repository.PaymentRepository;
import com.example.tourBooking.service.EmailService;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/user")
@CrossOrigin("*")
public class BookingController {

    private final BookingRepository bookingRepository;
    private final PaymentRepository paymentRepository;
    private final EmailService emailService;

    public BookingController(

            BookingRepository bookingRepository,
            PaymentRepository paymentRepository,
            EmailService emailService

    ) {

        this.bookingRepository = bookingRepository;
        this.paymentRepository = paymentRepository;
        this.emailService = emailService;

    }

    // ================= SAVE BOOKING =================

    @PostMapping("/booking")
    public Map<String, String> saveBooking(

            @RequestBody Map<String, Object> data

    ) {

        Booking booking = new Booking();

        booking.setName(
                (String) data.get("name")
        );

        booking.setEmail(
                (String) data.get("email")
        );

        booking.setPhone(
                (String) data.get("phone")
        );

        booking.setMembers(

                Integer.parseInt(
                        data.get("members").toString()
                )

        );

        booking.setPackageTitle(
                (String) data.get("packageTitle")
        );

        booking.setLocation(
                (String) data.get("location")
        );
        
        booking.setTravelDate(
        	    (String) data.get("travelDate")
        	);

        booking.setTotalAmount(

                Double.parseDouble(
                        data.get("totalAmount").toString()
                )

        );

        booking.setStatus("PENDING");

        bookingRepository.save(booking);

        // ================= PAYMENT =================

        Payment payment = new Payment();

        payment.setPaymentMethod(
                (String) data.get("paymentMethod")
        );

        payment.setAmount(

                Double.parseDouble(
                        data.get("totalAmount").toString()
                )

        );

        payment.setPaymentStatus("SUCCESS");

        paymentRepository.save(payment);

        // ================= RESPONSE =================

        Map<String, String> response =
                new HashMap<>();

        response.put(
                "message",
                "Booking Successful"
        );

        return response;

    }

    // ================= USER BOOKINGS =================

    @GetMapping("/mybookings/{email}")
    public List<Booking> getUserBookings(
            @PathVariable String email
    ) {

        return bookingRepository.findByEmail(email);

    }

    // ================= CANCEL BOOKING =================

    @DeleteMapping("/cancelbooking/{id}")
    public String cancelBooking(
            @PathVariable Long id
    ) {

        Booking booking =
                bookingRepository.findById(id).orElseThrow();

        booking.setStatus("CANCELLED");

        bookingRepository.save(booking);

        // SEND MAIL

        emailService.sendMail(

                booking.getEmail(),

                "Booking Cancelled",

                "Hello " +

                booking.getName() +

                ", Your booking for " +

                booking.getPackageTitle() +

                " has been CANCELLED. Thankyou for visiting BookMyTrip"

        );

        return "Booking Cancelled";

    }

    // ================= ADMIN VIEW BOOKINGS =================

    @GetMapping("/admin/bookings")
    public List<Booking> getBookings() {

        return bookingRepository.findAll();

    }

    // ================= APPROVE BOOKING =================

    @PutMapping("/admin/approve/{id}")
    public String approveBooking(
            @PathVariable Long id
    ) {

        Booking booking =
                bookingRepository.findById(id).orElseThrow();

        booking.setStatus("APPROVED");

        bookingRepository.save(booking);

        // SEND MAIL

        emailService.sendMail(

                booking.getEmail(),

                "Booking Approved",

                "Hello " +

                booking.getName() +

                ", Your booking for " +

                booking.getPackageTitle() +

                " has been APPROVED."

        );

        return "Booking Approved";

    }

    // ================= REJECT BOOKING =================

    @PutMapping("/admin/reject/{id}")
    public String rejectBooking(
            @PathVariable Long id
    ) {

        Booking booking =
                bookingRepository.findById(id).orElseThrow();

        booking.setStatus("REJECTED");

        bookingRepository.save(booking);

        // SEND MAIL

        emailService.sendMail(

                booking.getEmail(),

                "Booking Rejected",

                "Hello " +

                booking.getName() +

                ", Your booking for " +

                booking.getPackageTitle() +

                " has been REJECTED. Thank you for visiting BookMyTrip" 

        );

        return "Booking Rejected";

    }

}