package com.example.tourBooking.repository;

import com.example.tourBooking.entity.TourPackage;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PackageRepository
        extends JpaRepository<TourPackage, Long> {
}