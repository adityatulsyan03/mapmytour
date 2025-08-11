package com.example.mapmytour.dto;

import com.example.mapmytour.entity.TourPackage;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TourPackageDTO {
    private Long id;
    private String image;
    private String discountInPercentage;
    private String title;
    private String description;
    private String duration;
    private String actualPrice;
    private String discountedPrice;
    
    public TourPackage toTourPackage() {
        return TourPackage.builder()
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