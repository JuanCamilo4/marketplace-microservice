package com.proyectojava.marketplace.app.usuarios.infraestructure.rest.dto;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class ResponseRest<T> {

    private String status;
    private T data;
    private List<String> advice;

}
