package com.example.boykashop.repositories;

import java.util.*;

import org.springframework.data.domain.*;
import org.springframework.data.jpa.repository.JpaRepository;

import com.example.boykashop.models.Product;

public interface ProductRepository extends JpaRepository<Product, Long> {
    boolean existsByName(String name);
    Page<Product> findAll(Pageable pageable);   //page để phân trang, spring data jpa sẽ phân tích tên phương thức và tạo truy vấn tương ứng
}
