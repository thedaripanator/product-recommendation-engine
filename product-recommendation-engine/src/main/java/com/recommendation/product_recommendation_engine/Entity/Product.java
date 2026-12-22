package com.recommendation.product_recommendation_engine.Entity;


import jakarta.persistence.*;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Data
@Table(name="products")
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    @Column(columnDefinition = "TEXT")
    private String description;

    private String brand;

    private BigDecimal price;

    private BigDecimal originalPrice;

    private Integer stockQuantity;

    private String imageUrl;

    private Double averageRating;

    private Integer totalReviews;

    private Boolean isActive = true;

    private LocalDateTime createdAt=LocalDateTime.now();

    private LocalDateTime updatedAt=LocalDateTime.now();

    @ManyToOne
    @JoinColumn(name="category_id")
    private Category category;


}
