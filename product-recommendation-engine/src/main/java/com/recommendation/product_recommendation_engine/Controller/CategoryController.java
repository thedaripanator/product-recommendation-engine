package com.recommendation.product_recommendation_engine.Controller;


import com.recommendation.product_recommendation_engine.Entity.Category;
import com.recommendation.product_recommendation_engine.Service.CategoryService;
import com.recommendation.product_recommendation_engine.dto.request.CategoryRequestDTO;
import com.recommendation.product_recommendation_engine.dto.response.CategoryResponseDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/category")
public class CategoryController {

    @Autowired
    private CategoryService categoryService;

    @PostMapping("/add")
    public ResponseEntity<Category> addCategory(@RequestBody Category category){
        Category createdCategory=categoryService.addcategory(category);
        return new ResponseEntity<>(createdCategory, HttpStatus.CREATED);
    }

    @GetMapping("/fetchall")
    public ResponseEntity<List<CategoryResponseDTO>> fetchall(){
        List<CategoryResponseDTO> list=categoryService.fetchallcategory();
        return new ResponseEntity<>(list,HttpStatus.OK);
    }



    @GetMapping("/fetchById/{id}")
    public ResponseEntity<Category> fetchbyId(@PathVariable Long id){
        Category category=categoryService.findCategoryByIO(id);
        return new ResponseEntity<>(category,HttpStatus.OK);
    }


    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Void> deleteCategory(@PathVariable Long id){
        categoryService.deletecategory(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<CategoryResponseDTO> updateCategory(
            @PathVariable Long id,
            @RequestBody CategoryRequestDTO dto) {

        return ResponseEntity.ok(categoryService.updateCategory(id, dto));
    }
}
