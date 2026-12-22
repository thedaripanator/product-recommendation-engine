package com.recommendation.product_recommendation_engine.dto.request;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class CategoryRequestDTO {

    private String name;
    private String description;
    private String imageUrl;
    private Boolean isActive;
}