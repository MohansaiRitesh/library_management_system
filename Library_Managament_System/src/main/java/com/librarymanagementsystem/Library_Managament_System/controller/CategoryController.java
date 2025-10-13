package com.librarymanagementsystem.Library_Managament_System.controller;

import com.librarymanagementsystem.Library_Managament_System.dto.ApiResponse;
import com.librarymanagementsystem.Library_Managament_System.model.Category;
import com.librarymanagementsystem.Library_Managament_System.service.CategoryService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/categories")
public class CategoryController {

    private final CategoryService categoryService;
    public CategoryController(CategoryService categoryService) {
        this.categoryService = categoryService;
    }

    @PostMapping("/postcategory")
    public ResponseEntity<ApiResponse<Category>> createCategory(@Valid @RequestBody Category category) {
        Category savedCategory = categoryService.createCategory(category);
        return ResponseEntity.ok(new ApiResponse<>("success", "Category created successfully", savedCategory));
    }

    @GetMapping("/getcategories")
    public ResponseEntity<ApiResponse<List<Category>>> getAllCategories() {
        List<Category> categories = categoryService.getAllCategories();
        return ResponseEntity.ok(new ApiResponse<>("success", "Categories fetched", categories));
    }
}