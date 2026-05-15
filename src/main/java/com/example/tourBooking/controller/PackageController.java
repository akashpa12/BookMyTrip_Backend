package com.example.tourBooking.controller;

import com.example.tourBooking.entity.TourPackage;
import com.example.tourBooking.service.PackageService;

import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/api/admin")
@CrossOrigin("*")
public class PackageController {

    private final PackageService service;

    public PackageController(
            PackageService service
    ) {
        this.service = service;
    }

    @PostMapping("/package")
    public String addPackage(

            @RequestParam String title,
            @RequestParam String location,
            @RequestParam String description,
            @RequestParam Double price,
            @RequestParam MultipartFile image

    ) throws IOException {

        return service.addPackage(

                title,
                location,
                description,
                price,
                image

        );
    }
    
    
    @GetMapping("/packages")
    public List<TourPackage> getAllPackages() {

        return service.getAllPackages();

    }
    
 // DELETE PACKAGE
    @DeleteMapping("/package/{id}")
    public String deletePackage(
            @PathVariable Long id
    ) {

        service.deletePackage(id);

        return "Package Deleted Successfully";

    }
    
    
    @GetMapping("/package/{id}")
    public TourPackage getById(@PathVariable Long id) {
        return service.getById(id);
    }
    
    
    // UPDATE PACKAGE
    @PutMapping("/package/{id}")
    public String updatePackage(
            @PathVariable Long id,
            @RequestParam String title,
            @RequestParam String location,
            @RequestParam String description,
            @RequestParam Double price,
            @RequestParam(required = false) MultipartFile image
    ) throws IOException {

        return service.updatePackage(id, title, location, description, price, image);
    }
}