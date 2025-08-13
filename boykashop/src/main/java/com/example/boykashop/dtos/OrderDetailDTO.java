package com.example.boykashop.dtos;

import com.fasterxml.jackson.annotation.JsonProperty;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Data
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor

public class OrderDetailDTO {
    @JsonProperty("order_id")
    @Min(value = 1, message = "Order ID must be greater than 0")
    private long orderId;

    @JsonProperty("product_id")
    @Min(value = 1, message = "Product ID must be greater than 0")
    private long productId;

    private float price;

    @JsonProperty("number_of_products")
    @Min(value = 1, message = "Số lượng sản phẩm phải lớn hơn 0")
    private int numberOfProducts;

    @JsonProperty("total_money")
    @Min(value = 1, message = "Tổng tiền phải lớn hơn 0")
    private float totalMoney;

    private String color;
}
