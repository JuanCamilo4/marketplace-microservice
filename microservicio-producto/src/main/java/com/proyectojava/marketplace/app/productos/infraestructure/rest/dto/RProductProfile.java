package com.proyectojava.marketplace.app.productos.infraestructure.rest.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.List;

@Getter
@Setter
@ToString
@JsonInclude(JsonInclude.Include.NON_NULL)
public class RProductProfile {

    private String id;
    private String title;
    private String description;
    private String category;
    private List<String> images;
    private String createdAt;
    private String auditDate;
    private RProfile createdBy;

}
