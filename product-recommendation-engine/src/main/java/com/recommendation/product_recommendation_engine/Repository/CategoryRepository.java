package com.recommendation.product_recommendation_engine.Repository;

import com.recommendation.product_recommendation_engine.Entity.Category;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CategoryRepository extends JpaRepository<Category,Long> {
}
