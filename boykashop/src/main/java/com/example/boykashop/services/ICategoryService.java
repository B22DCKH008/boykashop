package com.example.boykashop.services;

import java.util.*;

import com.example.boykashop.dtos.CategoryDTO;
import com.example.boykashop.models.*;

public interface ICategoryService {
    Category createCategory(CategoryDTO categoryDTO);

    Category getCategoryById(long id);

    List<Category> getAllCategories();

    Category updateCategory(long categoryId, CategoryDTO categoryDTO);

    void deleteCategory(long id);
}
