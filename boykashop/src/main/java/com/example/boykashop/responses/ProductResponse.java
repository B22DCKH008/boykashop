package com.example.boykashop.responses;
import com.example.boykashop.models.Product;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.time.LocalDateTime;

import lombok.*;
import lombok.experimental.SuperBuilder;

@Data
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@SuperBuilder

public class ProductResponse extends BaseResponse {  // khác với ProductDTO, lược bỏ khi hiển thị
    private String name;
    private Float price;    
    private String thumbnail; 
    private String description; 
    @JsonProperty("category_id")
    private Long categoryId;
    public static ProductResponse fromProduct(Product product) {
        ProductResponse productResponse = ProductResponse.builder()
                .name(product.getName())
                .price(product.getPrice())
                .thumbnail(product.getThumbnail())
                .description(product.getDescription())
                .categoryId(product.getCategoryId().getId())
                .build();
        productResponse.setCreatedAt(product.getCreatedAt());
        productResponse.setUpdatedAt(product.getUpdatedAt());
        return productResponse;
    }
}
