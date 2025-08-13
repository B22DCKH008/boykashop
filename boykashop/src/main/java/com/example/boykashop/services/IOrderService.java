package com.example.boykashop.services;

import java.util.List;

import com.example.boykashop.dtos.OrderDTO;
import com.example.boykashop.exceptions.DataNotFoundException;
import com.example.boykashop.models.Order;


public interface IOrderService {
    Order createOrder(OrderDTO orderDTO) throws Exception;
    Order getOrder(Long id);
    Order updateOrder(Long id, OrderDTO orderDTO) throws DataNotFoundException;
    void deleteOrder(Long id);
    List<Order> findByUserId(Long userId);
}
