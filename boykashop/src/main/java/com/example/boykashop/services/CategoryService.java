package com.example.boykashop.services;

import java.util.*;

import org.springframework.stereotype.Service;

import com.example.boykashop.dtos.CategoryDTO;
import com.example.boykashop.models.*;
import com.example.boykashop.repositories.CategoryRepository;

import lombok.*;

@Service
@RequiredArgsConstructor // hàm tạo tự động cho các trường final

public class CategoryService implements ICategoryService {

    private final CategoryRepository categoryRepository;

    @Override
    public Category getCategoryById(long id) {
        return categoryRepository.findById(id).orElseThrow(() -> new RuntimeException("Category not found  "));
    }

    @Override
    public List<Category> getAllCategories() {
        return categoryRepository.findAll();
    }

    @Override
    public Category createCategory(CategoryDTO categoryDTO) {
        Category category = new Category();
        category.setName(categoryDTO.getName());
        return categoryRepository.save(category);
    }

    @Override
    public Category updateCategory(long categoryId, CategoryDTO categoryDTO) {
        Category newCategory = getCategoryById(categoryId); // giống this.getCategoryById(categoryId);
        newCategory.setName(categoryDTO.getName());
        return categoryRepository.save(newCategory);
    }

    @Override
    public void deleteCategory(long id) {
        categoryRepository.deleteById(id);
    }

}
