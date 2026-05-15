package com.example.tourBooking.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.tourBooking.entity.Booking;

public interface BookingRepository
        extends JpaRepository<Booking, Long> {
	List<Booking> findByEmail(String email);
}