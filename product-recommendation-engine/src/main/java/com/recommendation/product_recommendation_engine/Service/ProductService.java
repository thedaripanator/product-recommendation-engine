package com.recommendation.product_recommendation_engine.Service;

import com.recommendation.product_recommendation_engine.Entity.Category;
import com.recommendation.product_recommendation_engine.Entity.Product;
import com.recommendation.product_recommendation_engine.Repository.CategoryRepository;
import com.recommendation.product_recommendation_engine.Repository.ProductRepository;
import com.recommendation.product_recommendation_engine.dto.request.CategoryRequestDTO;
import com.recommendation.product_recommendation_engine.dto.request.ProductRequestDTO;
import com.recommendation.product_recommendation_engine.dto.response.CategoryResponseDTO;
import com.recommendation.product_recommendation_engine.dto.response.ProductResponseDTO;
import org.jspecify.annotations.Nullable;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {
    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private CategoryRepository categoryRepository;


    public ProductResponseDTO addproduct(ProductRequestDTO dto) {
        Category category = categoryRepository.findById(dto.getCategoryId())
                .orElseThrow(() -> new RuntimeException("Category not found"));

        Product product = new Product();

        product.setName(dto.getName());
        product.setDescription(dto.getDescription());
        product.setBrand(dto.getBrand());
        product.setPrice(dto.getPrice());
        product.setOriginalPrice(dto.getOriginalPrice());
        product.setStockQuantity(dto.getStockQuantity());
        product.setImageUrl(dto.getImageUrl());
        product.setIsActive(dto.getIsActive());

        product.setCategory(category);

        // Save product
        Product savedProduct = productRepository.save(product);

        // Convert Entity to Response DTO
        ProductResponseDTO response = getProductResponseDTO(savedProduct, category);

        return response;
    }

    private static ProductResponseDTO getProductResponseDTO(Product savedProduct, Category category) {
        ProductResponseDTO response = new ProductResponseDTO();

        response.setId(savedProduct.getId());
        response.setName(savedProduct.getName());
        response.setDescription(savedProduct.getDescription());
        response.setBrand(savedProduct.getBrand());
        response.setPrice(savedProduct.getPrice());
        response.setOriginalPrice(savedProduct.getOriginalPrice());
        response.setStockQuantity(savedProduct.getStockQuantity());
        response.setImageUrl(savedProduct.getImageUrl());
        response.setAverageRating(savedProduct.getAverageRating());
        response.setTotalReviews(savedProduct.getTotalReviews());
        response.setIsActive(savedProduct.getIsActive());

        response.setCategoryId(category.getId());
        response.setCategoryName(category.getName());

        response.setCreatedAt(savedProduct.getCreatedAt());
        response.setUpdatedAt(savedProduct.getUpdatedAt());
        return response;
    }

    public List<ProductResponseDTO> getallProduct() {

        List<Product> products=productRepository.findAll();
        return products.stream()
                .map(product -> {

                    ProductResponseDTO dto = new ProductResponseDTO();

                    dto.setId(product.getId());
                    dto.setName(product.getName());
                    dto.setDescription(product.getDescription());
                    dto.setBrand(product.getBrand());
                    dto.setPrice(product.getPrice());
                    dto.setOriginalPrice(product.getOriginalPrice());
                    dto.setStockQuantity(product.getStockQuantity());
                    dto.setImageUrl(product.getImageUrl());
                    dto.setAverageRating(product.getAverageRating());
                    dto.setTotalReviews(product.getTotalReviews());
                    dto.setIsActive(product.getIsActive());

                    dto.setCategoryId(product.getCategory().getId());
                    dto.setCategoryName(product.getCategory().getName());

                    dto.setCreatedAt(product.getCreatedAt());
                    dto.setUpdatedAt(product.getUpdatedAt());

                    return dto;
                })
                .toList();
    }


    public ProductResponseDTO getproductbyid(Long id) {
        Product product=productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));

        ProductResponseDTO response=getProductResponseDTO(product,product.getCategory());
        return response;
    }

    public void deleteproduct(Long id) {
        Product product=productRepository.findById(id)
                .orElseThrow(()-> new RuntimeException("Product Not Found"));
        productRepository.delete(product);
    }

    public  ProductResponseDTO updateProduct(Long id, ProductRequestDTO dto) {
        Product product=productRepository.findById(id)
                .orElseThrow(()-> new RuntimeException("Product Not Found"));

        Category category = categoryRepository.findById(dto.getCategoryId())
                .orElseThrow(() -> new RuntimeException("Category Not Found"));

        product.setName(dto.getName());
        product.setDescription(dto.getDescription());
        product.setBrand(dto.getBrand());
        product.setPrice(dto.getPrice());
        product.setOriginalPrice(dto.getOriginalPrice());
        product.setStockQuantity(dto.getStockQuantity());
        product.setImageUrl(dto.getImageUrl());
        product.setIsActive(dto.getIsActive());

        // Set the category
        product.setCategory(category);

        Product updated = productRepository.save(product);

        ProductResponseDTO response=getProductResponseDTO(updated,updated.getCategory());
        return response;
    }
}
