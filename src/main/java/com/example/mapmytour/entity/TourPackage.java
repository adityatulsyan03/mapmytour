package com.example.mapmytour.entity;

import com.example.mapmytour.dto.TourPackageDTO;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "tour_packages")
public class TourPackage {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @NotBlank(message = "Image URL is required")
    private String image;
    
    private String discountInPercentage;
    
    @NotBlank(message = "Title is required")
    private String title;
    
    @NotBlank(message = "Description is required")
    private String description;
    
    @NotBlank(message = "Duration is required")
    private String duration;
    
    @NotBlank(message = "Actual price is required")
    private String actualPrice;
    
    @NotBlank(message = "Discounted price is required")
    private String discountedPrice;
    
    public TourPackageDTO toTourPackageDTO() {
        return TourPackageDTO.builder()
                .id(id)
                .image(image)
                .discountInPercentage(discountInPercentage)
                .title(title)
                .description(description)
                .duration(duration)
                .actualPrice(actualPrice)
                .discountedPrice(discountedPrice)
                .build();
    }
}