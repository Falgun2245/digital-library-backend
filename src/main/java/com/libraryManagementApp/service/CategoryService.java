package com.libraryManagementApp.service;

import com.libraryManagementApp.customException.AlreadyExistException;
import com.libraryManagementApp.dto.CategoryDto;

import java.util.List;

public interface CategoryService {

    CategoryDto addCategory(CategoryDto categoryDto) throws AlreadyExistException;

    List<CategoryDto> getAllCategories();

    CategoryDto getCategoryById(Long categoryId);

    CategoryDto updateCategoryById(Long categoryId,CategoryDto categoryDto);

    void deleteCategoryById(Long categoryId);
}
