package com.example.boykashop.models;
import java.time.LocalDateTime;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@MappedSuperclass // đánh dấu đây là lớp cơ sở cho các thực thể khác
@SuperBuilder
public class BaseEntity {
    @Column(name = "created_at") 
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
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
