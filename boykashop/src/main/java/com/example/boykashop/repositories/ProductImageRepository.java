package com.example.boykashop.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.boykashop.models.ProductImage;

public interface ProductImageRepository extends JpaRepository<ProductImage, Long> {
    List<ProductImage> findByProductId(Long productId);
}
