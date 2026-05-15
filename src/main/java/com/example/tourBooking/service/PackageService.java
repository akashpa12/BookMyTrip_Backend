package com.example.tourBooking.service;

import com.example.tourBooking.entity.TourPackage;
import com.example.tourBooking.repository.PackageRepository;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.util.List;

@Service
public class PackageService {

    private final PackageRepository repository;

    public PackageService(PackageRepository repository) {
        this.repository = repository;
    }

    public String addPackage(

            String title,
            String location,
            String description,
            Double price,
            MultipartFile image

    ) throws IOException {

        // IMAGE FOLDER
        String uploadDir =
                System.getProperty("user.dir")
                + "/uploads/";

        File folder = new File(uploadDir);

        if (!folder.exists()) {
            folder.mkdir();
        }

        // IMAGE NAME
        String imageName =
                System.currentTimeMillis()
                + "_"
                + image.getOriginalFilename();

        // SAVE IMAGE
        image.transferTo(
                new File(uploadDir + imageName)
        );

        // SAVE DATABASE
        TourPackage tourPackage =
                new TourPackage();

        tourPackage.setTitle(title);
        tourPackage.setLocation(location);
        tourPackage.setDescription(description);
        tourPackage.setPrice(price);
        tourPackage.setImageName(imageName);

        repository.save(tourPackage);

        return "Package Added Successfully";
    }
    
 // GET ALL PACKAGES
    public List<TourPackage> getAllPackages() {

        return repository.findAll();

    }
    
    
 // DELETE PACKAGE
    public void deletePackage(Long id) {

        repository.deleteById(id);

    }
    
    // GET BY ID
    public TourPackage getById(Long id) {
        return repository.findById(id).orElseThrow(() -> new RuntimeException("Package not found"));
    }
    
    
 // UPDATE PACKAGE
    public String updatePackage(Long id,
            String title,
            String location,
            String description,
            Double price,
            MultipartFile image) throws IOException {

TourPackage pkg = repository.findById(id)
.orElseThrow(() -> new RuntimeException("Package not found"));

pkg.setTitle(title);
pkg.setLocation(location);
pkg.setDescription(description);
pkg.setPrice(price);

if (image != null && !image.isEmpty()) {
String fileName = System.currentTimeMillis() + "_" + image.getOriginalFilename();
String uploadDir = System.getProperty("user.dir") + "/uploads/";

File file = new File(uploadDir);
if (!file.exists()) file.mkdirs();

image.transferTo(new File(uploadDir + fileName));

pkg.setImageName(fileName);
}

repository.save(pkg);

return "Package Updated Successfully";
}
}