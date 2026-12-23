package com.recommendation.product_recommendation_engine.Controller;

import com.recommendation.product_recommendation_engine.Entity.Product;
import com.recommendation.product_recommendation_engine.Service.ProductService;
import com.recommendation.product_recommendation_engine.dto.request.CategoryRequestDTO;
import com.recommendation.product_recommendation_engine.dto.request.ProductRequestDTO;
import com.recommendation.product_recommendation_engine.dto.response.CategoryResponseDTO;
import com.recommendation.product_recommendation_engine.dto.response.ProductResponseDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/product")
public class ProductController {

    @Autowired
    private ProductService productService;

    @PostMapping("/addproduct")
    public ResponseEntity<ProductResponseDTO> addProduct(@RequestBody ProductRequestDTO product){
        ProductResponseDTO newProduct=productService.addproduct(product);
        return  new ResponseEntity<>(newProduct, HttpStatus.CREATED);
    }

    @GetMapping("/getallproduct")
    public ResponseEntity<List<ProductResponseDTO>> getallproduct(){
        List<ProductResponseDTO> list=productService.getallProduct();
        return new ResponseEntity<>(list,HttpStatus.OK);
    }

    @GetMapping("/getproduct/{id}")
    public ResponseEntity<ProductResponseDTO> getproductbyid(@PathVariable Long id){
        ProductResponseDTO product=productService.getproductbyid(id);
        return new ResponseEntity<>(product,HttpStatus.OK);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Void> deleteCategory(@PathVariable Long id){
        productService.deleteproduct(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<ProductResponseDTO> updateCategory(
            @PathVariable Long id,
            @RequestBody ProductRequestDTO dto) {

        return ResponseEntity.ok(productService.updateProduct(id, dto));
    }


}
