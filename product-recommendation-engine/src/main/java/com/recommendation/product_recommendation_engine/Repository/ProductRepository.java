package com.recommendation.product_recommendation_engine.Repository;

import com.recommendation.product_recommendation_engine.Entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductRepository extends JpaRepository<Product,Long> {
}
