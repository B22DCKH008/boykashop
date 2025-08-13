package com.example.boykashop.services;

import java.util.List;

import com.example.boykashop.dtos.OrderDetailDTO;
import com.example.boykashop.exceptions.DataNotFoundException;
import com.example.boykashop.models.OrderDetail;

public interface IOrderDetailService {
    OrderDetail createOrderDetail(OrderDetailDTO newOrderDetail) throws Exception;
    OrderDetail getOrderDetail(Long id) throws DataNotFoundException;
    OrderDetail updateOrderDetail(Long id, OrderDetailDTO newOrderDetailData)
            throws DataNotFoundException;
    void deleteById(Long id);
    List<OrderDetail> findByOrderId(Long orderId);
}
