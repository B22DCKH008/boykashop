package com.example.boykashop.services;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;

import com.example.boykashop.dtos.ProductDTO;
import com.example.boykashop.dtos.ProductImageDTO;
import com.example.boykashop.models.Product;
import com.example.boykashop.models.ProductImage;
import com.example.boykashop.responses.ProductResponse;

public interface IProductService {
    Product createProduct(ProductDTO productDTO) throws Exception;
    Product getProductById(long id) throws Exception;
    Page<ProductResponse> getAllProducts(PageRequest pageRequest);
    Product updateProduct(long productId, ProductDTO productDTO) throws Exception;
    void deleteProduct(long id);
    boolean existsByName(String name);
    ProductImage createProductImage(Long productId, ProductImageDTO productImageDTO) throws Exception;
}
