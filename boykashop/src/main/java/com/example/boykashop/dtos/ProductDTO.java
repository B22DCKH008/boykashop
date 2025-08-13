package com.example.boykashop.dtos;

import java.util.List;

import org.springframework.web.multipart.MultipartFile;

import com.example.boykashop.models.Product;
import com.fasterxml.jackson.annotation.JsonProperty;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Data
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ProductDTO {
    @NotEmpty(message = "Name cannot be empty")
    @Size(min = 1, max = 100, message = "Name must be between 3 and 100 characters")
    private String name;

    @Min(value = 0, message = "Price must be a positive number")
    private Float price;    

    private String thumbnail; 

    private String description; 

    @JsonProperty("category_id")
    private Long categoryId;


}
