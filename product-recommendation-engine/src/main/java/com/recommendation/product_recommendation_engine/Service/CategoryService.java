package com.recommendation.product_recommendation_engine.Service;

import com.recommendation.product_recommendation_engine.Entity.Category;
import com.recommendation.product_recommendation_engine.Repository.CategoryRepository;
import com.recommendation.product_recommendation_engine.dto.request.CategoryRequestDTO;
import com.recommendation.product_recommendation_engine.dto.response.CategoryResponseDTO;
import org.jspecify.annotations.Nullable;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoryService {

    @Autowired
    private CategoryRepository categoryRepository;


    public Category addcategory(Category category){
        return categoryRepository.save(category);
    }

    public List<CategoryResponseDTO> fetchallcategory() {
        List<Category> list=categoryRepository.findAll();

        return list.stream()
                .map(category -> {
                    return getCategoryResponseDTO(category);
                })
                .toList();
    }

    public Category findCategoryByIO(Long id) {

        Category category = categoryRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Category not found"));

        return category;
    }

    public void deletecategory(Long id) {
        Category category = categoryRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Category not found"));

        categoryRepository.delete(category);


    }

    public CategoryResponseDTO updateCategory(Long id, CategoryRequestDTO dto) {

        Category category = categoryRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Category not found"));

        category.setName(dto.getName());
        category.setDescription(dto.getDescription());
        category.setImageURL(dto.getImageUrl());
        category.setIsActive(dto.getIsActive());

        Category updated = categoryRepository.save(category);

        return getCategoryResponseDTO(updated);
    }

    private CategoryResponseDTO getCategoryResponseDTO(Category updated) {
        CategoryResponseDTO response = new CategoryResponseDTO();

        response.setId(updated.getId());
        response.setName(updated.getName());
        response.setDescription(updated.getDescription());
        response.setImageUrl(updated.getImageURL());
        response.setIsActive(updated.getIsActive());
        response.setCreatedAt(updated.getCreatedAt());
        response.setUpdatedAt(updated.getUpdatedAt());

        return response;
    }
}
