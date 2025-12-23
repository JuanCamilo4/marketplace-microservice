package com.proyectojava.marketplace.app.productos.domain.model;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.List;

@Getter
@Setter
@ToString
public class Product {

    private String id;
    private String title;
    private String description;
    private String category;
    private List<String> images;
    private String createdAt;
    private String auditDate;
    private String createdBy;

}
