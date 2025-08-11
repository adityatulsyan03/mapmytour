package com.example.mapmytour.controller;

import com.example.mapmytour.dto.TourPackageDTO;
import com.example.mapmytour.response.CustomResponse;
import com.example.mapmytour.service.TourPackageService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/api/tours")
@RequiredArgsConstructor
public class TourPackageController {
    
    private final TourPackageService service;
    
    @PostMapping
    public CustomResponse<TourPackageDTO> createTourPackage(@Valid @RequestBody TourPackageDTO tourPackageDTO) {
        return new CustomResponse<>(
                HttpStatus.CREATED,
                "Tour package created successfully",
                service.createTourPackage(tourPackageDTO)
        );
    }
    
    @GetMapping
    public CustomResponse<List<TourPackageDTO>> getAllTourPackages() {
        return new CustomResponse<>(
                HttpStatus.OK,
                "Tour packages fetched successfully",
                service.getAllTourPackages()
        );
    }
    
    @GetMapping("/{id}")
    public CustomResponse<TourPackageDTO> getTourPackageById(@PathVariable Long id) {
        return new CustomResponse<>(
                HttpStatus.OK,
                "Tour package fetched successfully",
                service.getTourPackageById(id)
        );
    }
}