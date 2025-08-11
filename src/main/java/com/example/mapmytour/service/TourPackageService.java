package com.example.mapmytour.service;

import com.example.mapmytour.dto.TourPackageDTO;
import com.example.mapmytour.entity.TourPackage;
import com.example.mapmytour.exception.ResourceNotFoundException;
import com.example.mapmytour.repository.TourPackageRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class TourPackageService {
    
    private final TourPackageRepository repository;
    
    public TourPackageDTO createTourPackage(TourPackageDTO tourPackageDTO) {
        TourPackage tourPackage = tourPackageDTO.toTourPackage();
        TourPackage savedTourPackage = repository.save(tourPackage);
        return savedTourPackage.toTourPackageDTO();
    }
    
    public List<TourPackageDTO> getAllTourPackages() {
        return repository.findAll()
                .stream()
                .map(TourPackage::toTourPackageDTO)
                .collect(Collectors.toList());
    }
    
    public TourPackageDTO getTourPackageById(Long id) {
        TourPackage tourPackage = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Tour package not found with id: " + id));
        return tourPackage.toTourPackageDTO();
    }
}