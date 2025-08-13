package com.example.boykashop.repositories;

import java.util.*;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.boykashop.models.OrderDetail;

public interface OrderDetailRepository extends JpaRepository<OrderDetail, Long> {
    List<OrderDetail> findByOrderId(Long orderId); //Select all order details by order ID
}
