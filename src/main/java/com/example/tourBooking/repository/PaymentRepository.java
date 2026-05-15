package com.example.tourBooking.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.tourBooking.entity.Payment;

public interface PaymentRepository
        extends JpaRepository<Payment, Long> {
}