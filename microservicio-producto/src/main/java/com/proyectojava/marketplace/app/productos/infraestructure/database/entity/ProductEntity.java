package com.proyectojava.marketplace.app.productos.infraestructure.database.entity;

import jakarta.persistence.Id;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;
import java.util.List;

@Document(collection = "products")
@Getter
@Setter
@ToString
public class ProductEntity {

    @Id
    private String id;
    private String title;
    private String description;
    private String category;
    private List<String> images;
    private String createdBy;
    private LocalDateTime createdAt;
    private LocalDateTime auditDate;

    public void onCreate() {
        this.createdAt = LocalDateTime.now();
        this.auditDate = LocalDateTime.now();
    }

    public void onUpdate() {
        this.auditDate = LocalDateTime.now();
    }

}
