package com.shop.demo.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Id;
import jakarta.persistence.MappedSuperclass;
import jakarta.persistence.PrePersist;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.CreatedBy;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedBy;
import org.springframework.data.annotation.LastModifiedDate;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.UUID;

@Data
@MappedSuperclass
@NoArgsConstructor
@AllArgsConstructor
public class AbstractEntity implements Serializable {
    @Serial
    private static final long serialVersionUID = 1L;
    @Id
    public String id;
    @CreatedBy
    @Column(
            name = "created_by",
            nullable = false,
            updatable = false
    )
    private String createdBy;
    @CreatedDate
    @Column(
            name = "created_at",
            updatable = false
    )
    private LocalDateTime createdAt = LocalDateTime.now();
    @LastModifiedBy
    @Column(
            name = "updated_by"
    )
    private String updatedBy;
    @LastModifiedDate
    @Column(
            name = "updated_at"
    )
    private LocalDateTime updatedAt = LocalDateTime.now();

    @PrePersist
    public void generateRandomDescription() {
        if (this.id == null) {
            this.id = UUID.randomUUID().toString().replace("-", "");
        }
        if (this.createdBy == null) {
            this.createdBy = "system";
        }
    }

}
