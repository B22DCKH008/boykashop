package com.example.boykashop.services;

import org.springframework.stereotype.Service;

import java.lang.classfile.ClassFile.Option;
import java.security.InvalidParameterException;
import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;

import com.example.boykashop.dtos.ProductDTO;
import com.example.boykashop.dtos.ProductImageDTO;
import com.example.boykashop.exceptions.DataNotFoundException;
import com.example.boykashop.models.Category;
import com.example.boykashop.models.Product;
import com.example.boykashop.models.ProductImage;
import com.example.boykashop.repositories.CategoryRepository;
import com.example.boykashop.repositories.ProductImageRepository;
import com.example.boykashop.repositories.ProductRepository;
import com.example.boykashop.responses.ProductResponse;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor

public class ProductService implements IProductService {
    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;
    private final ProductImageRepository productImageRepository;

    @Override
    public Product createProduct(ProductDTO productDTO) throws Exception {
        Category existCategory = categoryRepository.findById(productDTO.getCategoryId())
            .orElseThrow(() -> new DataNotFoundException("Category not found with id: " + productDTO.getCategoryId()));
        Product newProduct = Product.builder()
            .name(productDTO.getName())
            .price(productDTO.getPrice())
            .thumbnail(productDTO.getThumbnail())
            .description(productDTO.getDescription())
            .categoryId(existCategory)
            .build();
        return productRepository.save(newProduct);
    }

    @Override
    public Product getProductById(long id) throws Exception {
        return productRepository.findById(id).orElseThrow(() -> new RuntimeException("Product not found"));
    }

    @Override
    public Page<ProductResponse> getAllProducts(PageRequest pageRequest) {
        return productRepository.findAll(pageRequest)
            .map(product -> ProductResponse.fromProduct(product));
    }

    @Override
    public Product updateProduct(long productId, ProductDTO productDTO) throws Exception {
        Product existingProduct = getProductById(productId);
        if (existingProduct != null) {
            Category existCategory = categoryRepository.findById(productDTO.getCategoryId())
                .orElseThrow(() -> new DataNotFoundException("Category not found with id: " + productDTO.getCategoryId()));
            existingProduct.setName(productDTO.getName());
            existingProduct.setPrice(productDTO.getPrice());
            existingProduct.setThumbnail(productDTO.getThumbnail());
            existingProduct.setDescription(productDTO.getDescription());
            existingProduct.setCategoryId(existCategory);
            return productRepository.save(existingProduct);
        }
        return null;
    }

    @Override
    public void deleteProduct(long id) {
        productRepository.deleteById(id);
    }

    @Override
    public boolean existsByName(String name) {
        return productRepository.existsByName(name);
    }

    @Override
    public ProductImage createProductImage(Long productId, ProductImageDTO productImageDTO) throws Exception {
        Product existingProduct = productRepository.findById(productId)
            .orElseThrow(() -> new DataNotFoundException("Product not found with id: " + productId));
        ProductImage newProductImage = ProductImage.builder()
            .product(existingProduct)
            .imageUrl(productImageDTO.getImageUrl())
            .build();
        int size = productImageRepository.findByProductId(productId).size();
        if (size >= 5) {
            throw new InvalidParameterException("Cannot add more than 5 images for a product");
        }
        return productImageRepository.save(newProductImage);
    }
}
