package com.example.boykashop.models;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity //thực thể ánh xạ với bảng trong CSDL
@Table(name = "categories") //tên bảng trong CSDL
@Data
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor

public class Category {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) //tự động tăng id
    @Column(name = "id") //tên cột trong bảng
    private Long id;     // Long là kiểu đối tượng đc null, khác với kiểu nguyên thủy long

    @Column(nullable = false) //không được để trống
    private String name;
}
