package com.example.boykashop.dtos;

import com.example.boykashop.models.Category;
import com.fasterxml.jackson.annotation.JsonProperty;

import jakarta.validation.constraints.NotEmpty;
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

public class CategoryDTO {                        // 
    @NotEmpty(message = "phải nhập tên danh mục") //không được để trống
    @JsonProperty("name") //đặt tên trường khi chuyển đổi sang JSON
    private String name;
   
}
