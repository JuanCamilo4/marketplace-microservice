package com.proyectojava.marketplace.app.productos.domain.model;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class Category {

    private Long id;
    private String title;
    private String description;
    private String photo;
    private Long parent;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private String createdBy;

}
