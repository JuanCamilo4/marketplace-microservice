package com.proyectojava.marketplace.app.productos.domain.model;

import lombok.Data;

import java.util.List;

@Data
public class ProductProfile {

    private String id;
    private String title;
    private String description;
    private String category;
    private List<String> images;
    private String createdAt;
    private String auditDate;
    private Profile createdBy;

}
