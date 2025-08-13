package com.example.boykashop.responses;
import java.time.LocalDateTime;

import com.fasterxml.jackson.annotation.JsonProperty;

import jakarta.persistence.Column;
import jakarta.persistence.MappedSuperclass;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import lombok.*;
import lombok.experimental.SuperBuilder;

@Data
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@MappedSuperclass // đánh dấu đây là lớp cơ sở cho các thực thể khác
@SuperBuilder

public class BaseResponse { 
    @JsonProperty("created_at") 
    private LocalDateTime createdAt;

    @JsonProperty("updated_at") 
    private LocalDateTime updatedAt;

    @PrePersist                 // ánh xạ với bảng trong CSDL
    protected void onCreate() {
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
    }
    @PreUpdate                  // tự động cập nhật thời gian khi có thay đổi
    protected void onUpdate() {
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
    }
}
