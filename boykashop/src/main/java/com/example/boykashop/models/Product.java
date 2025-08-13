package com.example.boykashop.models;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;

@Entity 
@Table(name = "products") 
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@SuperBuilder

public class Product extends BaseEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) 
    private Long id;

    private String name;

    @Column(nullable = false) // không được để trống
    private Float price;

    @Column(length = 400) 
    private String thumbnail;

    private String description;

    
    @ManyToOne // nhiều sản phẩm thuộc về một danh mục
    @JoinColumn(name = "category_id") // tên cột trong bảng
    private Category categoryId;
}
