package com.libraryManagementApp.service.Imp;

import com.libraryManagementApp.customException.AlreadyExistException;
import com.libraryManagementApp.customException.IdNotFoundException;
import com.libraryManagementApp.dto.CategoryDto;
import com.libraryManagementApp.entity.CategoryEntity;
import com.libraryManagementApp.repository.CategoryRepository;
import com.libraryManagementApp.service.CategoryService;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class CategoryServiceImp implements CategoryService {

    private CategoryRepository categoryRepository;
    private ModelMapper modelMapper;

    @Autowired
    public CategoryServiceImp(CategoryRepository categoryRepository,ModelMapper modelMapper) {

        this.categoryRepository=categoryRepository;
        this.modelMapper=modelMapper;
    }

    @Override
    public CategoryDto addCategory(CategoryDto categoryDto) throws AlreadyExistException {

        CategoryEntity convertToEntity = modelMapper.map(categoryDto,CategoryEntity.class);

        convertToEntity.setCategoryCreateTime(LocalDateTime.now());
        convertToEntity.setCategoryUpdateTime(LocalDateTime.now());

        if(categoryNameAlreadyExist(convertToEntity.getCategoryName())) {

            throw new AlreadyExistException("book category is already exist!!!");
        }

        CategoryEntity addedCategory = categoryRepository.save(convertToEntity);

        return modelMapper.map(addedCategory,CategoryDto.class);
    }

    @Override
    public List<CategoryDto> getAllCategories() {

        List<CategoryEntity> categoriesList = categoryRepository.findAll();

        return categoriesList.stream().
                map(categoryEntity -> modelMapper.map(categoryEntity,CategoryDto.class))
                .collect(Collectors.toList());
    }

    @Override
    public CategoryDto getCategoryById(Long categoryId) {

        CategoryEntity categoryById = categoryRepository.findById(categoryId).orElseThrow(() -> new IdNotFoundException("is not found!!!",categoryId));

        return modelMapper.map(categoryById,CategoryDto.class);
    }

    @Override
    public CategoryDto updateCategoryById(Long categoryId,CategoryDto categoryDto) {

        CategoryEntity categoryById = categoryRepository.findById(categoryId).orElseThrow(() -> new IdNotFoundException("is not found!!!",categoryId));

        categoryById.setCategoryName(categoryDto.getCategoryName());
        categoryById.setCategoryUpdateTime(LocalDateTime.now());

        CategoryEntity updatedCategory = categoryRepository.save(categoryById);

        return modelMapper.map(updatedCategory,CategoryDto.class);
    }

    @Override
    public void deleteCategoryById(Long categoryId) {

        if(!categoryRepository.existsById(categoryId)) {

            throw new IdNotFoundException("is not found",categoryId);
        }
        else {

            categoryRepository.deleteById(categoryId);
        }
    }

    public boolean categoryNameAlreadyExist(String categoryName) {

        if(!categoryRepository.findByCategoryName(categoryName).isEmpty()) {

            return true;
        }
        else {
            return false;
        }
    }
}