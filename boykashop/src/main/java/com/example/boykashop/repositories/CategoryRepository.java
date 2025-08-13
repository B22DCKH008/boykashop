package com.example.boykashop.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.boykashop.models.Category;

public interface CategoryRepository extends JpaRepository<Category, Long> {
    
    
}
