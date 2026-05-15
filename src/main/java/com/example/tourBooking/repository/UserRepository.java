package com.example.tourBooking.repository;

import com.example.tourBooking.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {

    // ✅ FIXED METHOD NAME
    Optional<User> findByEmail(String email);
}