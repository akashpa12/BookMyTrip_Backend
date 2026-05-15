package com.example.tourBooking.controller;

import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.tourBooking.entity.TourPackage;
import com.example.tourBooking.service.PackageService;

@RestController
@CrossOrigin("*")
public class UserController {

    private final PackageService service;

    public UserController(PackageService service) {

        this.service = service;
    }

    // USER VIEW PACKAGES
    @GetMapping("/api/user/packages")
    public List<TourPackage> getAllPackages() {

        return service.getAllPackages();
    }
}