package com.libraryManagementApp.controller;

import com.libraryManagementApp.customException.AlreadyExistException;
import com.libraryManagementApp.dto.CategoryDto;
import com.libraryManagementApp.service.CategoryService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v7/categories")
public class CategoryController {

    private CategoryService categoryService;

    @Autowired
    public CategoryController(CategoryService categoryService) {

        this.categoryService=categoryService;
    }

    @PostMapping("/admin/create/category")
    public ResponseEntity<CategoryDto> createCategory(@Valid @RequestBody CategoryDto categoryDto) throws AlreadyExistException {

        return ResponseEntity.status(HttpStatus.CREATED).body(categoryService.addCategory(categoryDto));
    }

    @GetMapping("/public/getAll/category")
    public ResponseEntity<List<CategoryDto>> getAllCategory() {

        return new ResponseEntity<>(categoryService.getAllCategories(),HttpStatus.OK);
    }

    @GetMapping("/admin/get/category/by/category/{categoryId}")
    public ResponseEntity<CategoryDto> getCategoryById(@PathVariable("categoryId") Long categoryId) {

        return ResponseEntity.status(HttpStatus.OK).body(categoryService.getCategoryById(categoryId));
    }

    @PutMapping("/admin/update/category/by/category/{categoryId}")
    public ResponseEntity<CategoryDto> updateCategoryById(@PathVariable("categoryId") Long categoryId,
                                                           @Valid @RequestBody CategoryDto categoryDto) {

        return new ResponseEntity<>(categoryService.updateCategoryById(categoryId,categoryDto), HttpStatus.OK);
    }

    @DeleteMapping("/admin/delete/category/by/category/{categoryId}")
    public ResponseEntity<String> deleteCategoryById(@PathVariable("categoryId") Long categoryId) {

        categoryService.deleteCategoryById(categoryId);
        return ResponseEntity.status(HttpStatus.OK).body("category has deleted successfully");
    }
}
