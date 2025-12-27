package com.proyectojava.marketplace.app.productos.infraestructure.rest.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Data
@JsonInclude(JsonInclude.Include.NON_NULL)
public class RCategory {

    private Long id;
    private String title;
    private String description;
    private String photo;
    private Long parent;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private String createdBy;
    private List<RCategory> subCategories = new ArrayList<>();

}
